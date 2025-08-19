package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0n8D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427100n8D implements IJavaMethod {
    public final WeakReference<Context> a;
    public final WeakReference<IShareInfoProvider> b;

    public C1427100n8D(WeakReference<Context> weakReference, IShareInfoProvider iShareInfoProvider) {
        this.a = weakReference;
        this.b = new WeakReference<>(iShareInfoProvider);
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        boolean z;
        Context context;
        ShareInfo shareInfo;
        JSONObject jSONObject2 = jsMsg.params;
        if (jSONObject2 != null) {
            jSONObject2.optString(MiPushMessage.KEY_TITLE);
            jSONObject2.optString("desc");
            jSONObject2.optString("image");
            jSONObject2.optString("url");
            String strOptString = jSONObject2.optString("platform");
            String strOptString2 = jSONObject2.optString("type");
            if (jSONObject2.optInt("half_screen") == 1) {
                z = true;
            } else {
                z = false;
            }
            WeakReference<Context> weakReference = this.a;
            if (weakReference == null) {
                context = null;
            } else {
                context = weakReference.get();
            }
            if (!StringUtils.isEmpty(strOptString) && context != null) {
                C1873907Fm c1873907Fm = new C1873907Fm();
                if ("live_room".equals(strOptString2)) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("url_extra");
                    HashMap map = new HashMap();
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj = jSONObjectOptJSONObject.get(next);
                            if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                                map.put(next, String.valueOf(obj));
                            }
                        }
                    }
                    Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
                    if (currentRoom != null && currentRoom.getShareUrl() != null) {
                        Uri.Builder builderBuildUpon = Uri.parse(currentRoom.getShareUrl()).buildUpon();
                        for (Map.Entry entry : map.entrySet()) {
                            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                        }
                        builderBuildUpon.appendQueryParameter("share_ht_uid", String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr()));
                        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
                        C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(currentRoom);
                        c20675715oeBuildUponRoom.LIZ = strOptString;
                        c20675715oeBuildUponRoom.LJJIIZ = map;
                        c20675715oeBuildUponRoom.LJIILJJIL = builderBuildUpon.toString();
                        c20675715oeBuildUponRoom.LLFZ = z;
                        c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
                        c1873907Fm.LIZIZ = (Activity) context;
                        iLiveShareService.share(c1873907Fm.LIZ(), "shareMethod", LiveShareType.SHARE_THIRD, null);
                        jSONObject.put("code", 1);
                        return;
                    }
                    jSONObject.put("code", 0);
                    return;
                }
                if ("open_platform".equals(strOptString2)) {
                    ILiveShareService iLiveShareService2 = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
                    C20675715oe c20675715oeBuilder = ShareParams.builder();
                    c20675715oeBuilder.LIZ = strOptString;
                    c20675715oeBuilder.LJJIIZI = true;
                    c20675715oeBuilder.LLFZ = z;
                    c1873907Fm.LIZLLL = c20675715oeBuilder.LIZ();
                    c1873907Fm.LIZIZ = (Activity) context;
                    iLiveShareService2.share(c1873907Fm.LIZ(), "shareMethod", LiveShareType.SHARE_THIRD, null);
                    jSONObject.put("code", 1);
                    return;
                }
                int i = 1;
                if (this.b.get() != null && (shareInfo = this.b.get().getShareInfo()) != null && shareInfo.getUrl() != null) {
                    Uri.Builder builderBuildUpon2 = Uri.parse(shareInfo.getUrl()).buildUpon();
                    builderBuildUpon2.appendQueryParameter("share_ht_uid", String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr()));
                    ILiveShareService iLiveShareService3 = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
                    C20675715oe c20675715oeBuilder2 = ShareParams.builder();
                    c20675715oeBuilder2.LIZ = strOptString;
                    c20675715oeBuilder2.LJIILL = shareInfo.getTitle();
                    c20675715oeBuilder2.LJIIZILJ = shareInfo.getDescription();
                    c20675715oeBuilder2.LJIJ = shareInfo.getImage();
                    c20675715oeBuilder2.LJIILJJIL = builderBuildUpon2.toString();
                    c20675715oeBuilder2.LLFZ = z;
                    c1873907Fm.LIZLLL = c20675715oeBuilder2.LIZ();
                    c1873907Fm.LIZIZ = (Activity) context;
                    iLiveShareService3.share(c1873907Fm.LIZ(), "shareMethod", LiveShareType.SHARE_THIRD, null);
                } else {
                    i = 0;
                }
                jSONObject.put("code", i);
            }
        }
    }
}
