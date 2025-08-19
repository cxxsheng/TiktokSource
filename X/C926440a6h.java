package X;

import Y.ACListenerS6S1300000_22;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0a6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926440a6h extends AbstractC1331620keD {
    public Room h;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    @Override // X.AbstractC874340YBp
    public final int[] j2() {
        return C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
    }

    @Override // X.AbstractC1331620keD
    public final void q2() {
        if (this.h == null) {
            return;
        }
        this.b.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(UnitUtils.dp2px(2.0d)));
        this.b.setOutlineProvider(new C10838045p(UnitUtils.dp2px(2.0d)));
        this.b.setClipToOutline(true);
        if (this.h.getCover() != null && this.h.getCover().getUrls() != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(this.h.getCover().getUrls()));
            int[] iArrJ2 = j2();
            if (iArrJ2 != null) {
                lightenImageRequestBuilderLoad.LIZLLL(iArrJ2);
            }
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.callerId("LiveChallengeDetail");
            lightenImageRequestBuilderLoad.display();
        }
    }

    public C926440a6h(View view, String str, InterfaceC1477705jg interfaceC1477705jg) {
        super(view);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.b = smartImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS6S1300000_22(this, view, interfaceC1477705jg, str, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1331620keD
    public final void p2(int i, Aweme aweme, boolean z) {
        bind(aweme, i);
        this.a = aweme;
        Room room = (Room) ModelXCastToKt.getFlexOriginInstance(aweme.getLiveRoom());
        this.h = room;
        if (room != null) {
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0a6e
                public CallbackRunnable _d_p;

                /* JADX WARN: Can't wrap try/catch for region: R(16:6|(14:31|(0)|14|(1:22)|23|(3:25|(1:27)(1:29)|28)|48|34|(1:36)|37|(4:40|(1:55)(3:52|43|56)|53|38)|50|46|47)(1:10)|11|(1:13)(1:30)|14|(3:16|18|22)|23|(0)|48|34|(0)|37|(1:38)|50|46|47) */
                /* JADX WARN: Code restructure failed: missing block: B:44:0x0136, code lost:
                
                    r4 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:45:0x0137, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.cha2.l.LiveChallengeDetailAwemeViewHolder$1", "ru", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                 */
                /* JADX WARN: Removed duplicated region for block: B:25:0x00ce  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00fe A[Catch: Exception -> 0x0136, TryCatch #0 {Exception -> 0x0136, blocks: (B:34:0x00e8, B:36:0x00fe, B:37:0x010c, B:38:0x0114, B:40:0x011a, B:43:0x012e), top: B:48:0x00e8 }] */
                /* JADX WARN: Removed duplicated region for block: B:40:0x011a A[Catch: Exception -> 0x0136, TryCatch #0 {Exception -> 0x0136, blocks: (B:34:0x00e8, B:36:0x00fe, B:37:0x010c, B:38:0x0114, B:40:0x011a, B:43:0x012e), top: B:48:0x00e8 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 342
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC926410a6e.run():void");
                }
            });
            q2();
        }
    }
}
