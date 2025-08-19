package X;

import Y.ATListenerS628S0100000_22;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.AppLogOptAB;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C922180Zzp implements InterfaceC922090Zzg {
    public Map<String, String> LIZ;
    public View LIZIZ;
    public View LIZJ;
    public boolean LIZLLL;
    public PreviewExposeData LJ;
    public boolean LJFF;
    public DmtTextView LJI;
    public LottieAnimationView LJII;

    @Override // X.InterfaceC922090Zzg
    public void LIZIZ() {
    }

    @Override // X.InterfaceC922090Zzg
    public void onHolderResume() {
    }

    public final void LIZLLL() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from : ");
        sb.append("click_from_outer");
        C1EWD.LIZJ(3, "LiveEntranceAreaProcessor", StringBuilderCache.release(sb));
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-main_big_enter_live_trytolocate_cache_first"), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = this.LIZ;
        if (map != null) {
            linkedHashMap.putAll(map);
            linkedHashMap.put("action_type", "click");
            if (this.LJFF) {
                str = "icon";
            } else {
                str = "other";
            }
            linkedHashMap.put("press_area", str);
            LIZJ(linkedHashMap);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_area_play", linkedHashMap, "com.ss.android.ugc.aweme.feed.entrancev2.DefaultLiveEntranceAreaProcessor", "com.ss.android.ugc.aweme.feed.entrancev2.DefaultLiveEntranceAreaProcessor", "mocEntranceClickEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC922090Zzg
    public void onViewHolderSelected(int i) {
        AppLogOptAB.LIZJ.getClass();
        if (!AppLogOptAB.LJI()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> map = this.LIZ;
            if (map != null) {
                linkedHashMap.putAll(map);
                linkedHashMap.put("action_type", "show");
                LIZJ(linkedHashMap);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_area_show", linkedHashMap, "com.ss.android.ugc.aweme.feed.entrancev2.DefaultLiveEntranceAreaProcessor", "com.ss.android.ugc.aweme.feed.entrancev2.DefaultLiveEntranceAreaProcessor", "mocEntranceShowEvent", "()V", "0");
        }
    }

    public final void LIZJ(Map<String, String> map) {
        String str;
        boolean z;
        String str2;
        String str3;
        PreviewExposeData previewExposeData = this.LJ;
        if (previewExposeData != null && previewExposeData.getStyle() == 5) {
            str = "22";
        } else {
            str = "20";
        }
        map.put("word_size", str);
        PreviewExposeData previewExposeData2 = this.LJ;
        if (previewExposeData2 != null && previewExposeData2.getStyle() == 6) {
            z = true;
        } else {
            z = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_button", str2);
        PreviewExposeData previewExposeData3 = this.LJ;
        if (previewExposeData3 == null || previewExposeData3.getStyle() != 7) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        map.put("is_respiratory_effect", str3);
        PreviewExposeData previewExposeData4 = this.LJ;
        if (previewExposeData4 == null || previewExposeData4.getStyle() != 4) {
            str4 = "0";
        }
        map.put("is_press_feedback", str4);
    }

    @Override // X.InterfaceC922090Zzg
    public void LIZ(View itemView, Room room, VHPreviewContext vHPreviewContext, Map mobMap, boolean z) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        this.LIZIZ = itemView;
        this.LIZ = mobMap;
        this.LIZLLL = z;
        this.LJ = room.exposeData;
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o5i);
        this.LJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2l__res_0x7f0ab9fa);
        this.LJII = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_z_res_0x7f0a5f46);
        this.LJFF = false;
        LongPressLayout longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p23);
        if (longPressLayout != null) {
            longPressLayout.setTapListener(new ATListenerS628S0100000_22(this, 4));
        }
    }
}
