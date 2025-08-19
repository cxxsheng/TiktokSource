package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Aj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274770Aj2 extends AbstractC1816306xC<C274780Aj3> implements IMiddlewarePageFilter {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public int LJIILL;
    public String LJIJJLI;
    public boolean LJIL;
    public final Map<String, String> LJIILLIIL = Collections.synchronizedMap(new HashMap());
    public final Map<String, String> LJIIZILJ = Collections.synchronizedMap(new HashMap());
    public final Map<String, String> LJIJ = Collections.synchronizedMap(new HashMap());
    public final Map<String, String> LJIJI = Collections.synchronizedMap(new HashMap());
    public int LJIJJ = -1;
    public String LJJ = null;
    public String LJJI = null;
    public TypeToken<HashMap<String, Object>> LJJIFFI = null;
    public final boolean LJJII = new SettingKey<Boolean>() { // from class: X.080Z
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue().booleanValue();

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getApplySource() {
        return this.LJIJJLI;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final int getApplyType() {
        return this.LJIJJ;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getAutoLinkMic() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getAutoLinkMicFromSecUid() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getAutoLinkMicFromType() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getAutoLinkMicFromUid() {
        return this.LJIIL;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getAutoLinkMicReplyAction() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getChatAutoJoin() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getDistributeSource() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final boolean getFromContinueLinkMic() {
        return this.LJIL;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getLinkMicFloatHint() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getMatchAutoJoin() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getMatchType() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getPreviousPage() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getRelevantLiveEnterRoomExtraParams() {
        return this.LJJI;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getRoomTag() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getShootWay() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final boolean isNeedOpenInvite() {
        return this.LJII;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String LIZJ() {
        return this.LJIJ.get("group_member_id");
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getAnchorIdentity() {
        String str;
        Map<String, String> map = this.LIZ;
        if (map == null || (str = map.get("live_recommend_info")) == null || str.isEmpty()) {
            return null;
        }
        if (this.LJJIFFI == null) {
            this.LJJIFFI = new TypeToken<HashMap<String, Object>>() { // from class: X.01kw
            };
        }
        HashMap map2 = (HashMap) GsonProtectorUtils.fromJson(GsonHelper.get(), str, this.LJJIFFI.getType());
        if (map2 != null && (map2.get("anchor_identity") instanceof String)) {
            return (String) map2.get("anchor_identity");
        }
        return "";
    }

    public final void LJII(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LJIIL = str;
    }

    public final void LJIIIZ(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIJ(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIJJI(String str) {
        this.LJ = str;
    }

    public final void LJIIL(String str) {
        this.LJJ = str;
    }

    public final void LJIILIIL(String str) {
        this.LJFF = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setApplySource(String str) {
        this.LJIJJLI = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setApplyType(int i) {
        this.LJIJJ = i;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setAutoLinkMic(String str) {
        this.LJIIIZ = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setAutoLinkMicFromSecUid(String str) {
        this.LJIIJ = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setAutoLinkMicReplyAction(String str) {
        this.LJIIJJI = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setChatAutoJoin(String str) {
        this.LIZJ = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setLinkMicFloatHint(String str) {
        this.LJIILJJIL = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setPreviousPage(String str) {
        this.LIZIZ = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void setRelevantLiveEnterRoomExtraParams(String str) {
        this.LJJI = str;
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void putMapIntoCommonParams(Map<String, String> map) {
        this.LJIILLIIL.putAll(map);
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void clearFirstRoomMap(boolean z) {
        if (z) {
            this.LJIJ.clear();
        } else {
            this.LJIIZILJ.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final String getCommonParams(String str) {
        return this.LJIILLIIL.get(str);
    }

    public static void LJI(Map map) {
        if (map != null && LiveFlavorUtils.isDouyin && map.containsKey("enter_from_ad_type") && !TextUtils.isEmpty((CharSequence) map.get("enter_from_ad_type"))) {
            map.put("enter_from_merge", map.get("enter_from_ad_type"));
            map.remove("enter_from_ad_type");
        }
    }

    public final void LJFF(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            this.LJIIZILJ.put(str, bundle.getString(str, ""));
        }
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        String desktopParams;
        super.filter(map);
        map.putAll(this.LJIJI);
        map.putAll(this.LJIILLIIL);
        map.putAll(this.LJIIZILJ);
        if (this.LJJII) {
            map.putAll(this.LJIJ);
        }
        LJI(map);
        String str = this.LJIIIIZZ;
        if (str != null) {
            map.put("distribute_source", str);
        }
        map.put("room_rank", String.valueOf(this.LJIILL));
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (desktopParams = iHostBusiness.getDesktopParams()) != null) {
            map.put("launch_method", desktopParams);
        }
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void putCommonParams(String str, String str2) {
        this.LJIILLIIL.put(str, str2);
    }

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
    public final void putMapIntoFirstRoomMap(Map<String, String> map, boolean z) {
        if (z) {
            this.LJIJ.putAll(map);
        } else {
            this.LJIIZILJ.putAll(map);
        }
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, C274780Aj3 c274780Aj3) {
        String desktopParams;
        C274780Aj3 c274780Aj32 = c274780Aj3;
        super.filter(map, c274780Aj32);
        map.putAll(this.LJIILLIIL);
        map.putAll(this.LJIIZILJ);
        map.putAll(this.LJIJ);
        if (c274780Aj32 != null) {
            if (!StringUtils.isEmpty(c274780Aj32.LIZIZ)) {
                map.put("event_page", c274780Aj32.LIZIZ);
            }
            if (!StringUtils.isEmpty(c274780Aj32.LIZJ)) {
                map.put("event_module", c274780Aj32.LIZJ);
            }
            if (!StringUtils.isEmpty(c274780Aj32.LIZLLL)) {
                map.put("source", c274780Aj32.LIZLLL);
            }
            if (!StringUtils.isEmpty(c274780Aj32.LJ)) {
                map.put("enter_from", c274780Aj32.LJ);
            }
            if (!StringUtils.isEmpty(c274780Aj32.LIZ)) {
                map.put("event_belong", c274780Aj32.LIZ);
            }
            if (!StringUtils.isEmpty(c274780Aj32.LJFF)) {
                map.put("event_type", c274780Aj32.LJFF);
            }
            if (!StringUtils.isEmpty(c274780Aj32.LJI)) {
                map.put("action_type", c274780Aj32.LJI);
            }
            if (!StringUtils.isEmpty(null)) {
                map.put("top_message_type", null);
            }
            LJI(map);
            String str = this.LJIIIIZZ;
            if (str != null) {
                map.put("distribute_source", str);
            }
            map.put("room_rank", String.valueOf(this.LJIILL));
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null && (desktopParams = iHostBusiness.getDesktopParams()) != null) {
                map.put("launch_method", desktopParams);
            }
        }
    }
}
