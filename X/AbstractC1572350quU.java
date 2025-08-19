package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.google.common.base.Strings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0quU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1572350quU extends AbstractC1572370quW {
    public long LIZIZ;
    public boolean LIZJ;
    public InterfaceC1572410qua LIZLLL;

    @Override // X.AbstractC1572370quW
    public final String LIZIZ() {
        return "3345";
    }

    public final void LJII(Context context, Aweme aweme, String refer) {
        int imageIndex;
        Intrinsics.checkNotNullParameter(refer, "refer");
        AbstractC1572370quW.LIZLLL(context, aweme);
        InterfaceC1572410qua interfaceC1572410qua = this.LIZLLL;
        if (interfaceC1572410qua != null) {
            imageIndex = interfaceC1572410qua.getImageIndex();
        } else {
            imageIndex = -1;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_time", Long.valueOf(System.currentTimeMillis() - this.LIZIZ));
        linkedHashMap.put("image_list", Integer.valueOf(imageIndex + 1));
        C0YSZ.LIZ(aweme, "realtime_click", refer, linkedHashMap);
    }

    public void LJI(ViewGroup viewContainer, JSONObject componentData, boolean z, Aweme aweme) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        boolean z2;
        ArrayList arrayListArrayListOf;
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        JSONArray jSONArrayOptJSONArray = componentData.optJSONArray("attach_text");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.evc);
        DuxTextSwitcher duxTextSwitcher = (DuxTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.b36);
        if (z && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (duxTextSwitcher != null) {
                duxTextSwitcher.setVisibility(0);
            }
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewContainer.getContext(), R.color.__res_0x7f0624f7);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewContainer.getContext(), R.color.__res_0x7f0602ca);
            }
            if (componentData.optInt("is_start_carousel") == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            long jOptLong = componentData.optLong("carousel_frequency");
            if (z2) {
                arrayListArrayListOf = new ArrayList();
                if (jSONArrayOptJSONArray.length() != 0) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (strOptString != null && (!Strings.isNullOrEmpty(strOptString))) {
                            arrayListArrayListOf.add(strOptString);
                        }
                    }
                }
            } else {
                arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(jSONArrayOptJSONArray.optString(0));
            }
            if (duxTextSwitcher != null) {
                duxTextSwitcher.LIZ(new C859610Xh6(new C859660XhB(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Float.valueOf(12.0f), null, 12), new C859600Xh5(jOptLong, 5), new C859620Xh7(arrayListArrayListOf), null, false, 0, null, 422));
                duxTextSwitcher.e = 0;
                duxTextSwitcher.f = 0;
                duxTextSwitcher.LIZIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextSwitcher, new ACListenerS16S0200000_2(this, aweme, 1262));
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
        if (duxTextSwitcher != null) {
            duxTextSwitcher.setVisibility(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b A[PHI: r6
      0x011b: PHI (r6v1 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:49:0x0117, B:8:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1572370quW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJ(android.view.ViewGroup r8, org.json.JSONObject r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, android.view.View.OnClickListener r11) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1572350quU.LJ(android.view.ViewGroup, org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme, android.view.View$OnClickListener):void");
    }
}
