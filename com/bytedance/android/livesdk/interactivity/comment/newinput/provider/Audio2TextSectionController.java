package com.bytedance.android.livesdk.interactivity.comment.newinput.provider;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.AnonymousClass0838;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C1487450ohY;
import X.C1575750qzy;
import X.C1583280rC7;
import X.C1618310s6c;
import X.C1621630sBy;
import X.C274780Aj3;
import X.InterfaceC1394790mI6;
import X.InterfaceC1448940nhR;
import X.InterfaceC1618280s6Z;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.Audio2TextSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.Audio2TextBtnView;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioComposePageViewPager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public final class Audio2TextSectionController extends AbstractC1581920r9v implements InterfaceC1618280s6Z {
    public final AudioComposePageViewPager c;
    public Audio2TextBtnView d;
    public TextView e;
    public boolean f;
    public final Integer g;
    public C1618310s6c h;
    public int i;
    public int j;
    public final Lazy k;
    public final Lazy l;

    @Override // X.InterfaceC1618280s6Z
    public final void LIZ(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC1618280s6Z
    public final void LIZLLL(long j, String str) {
    }

    @Override // X.InterfaceC1618280s6Z
    public final void LJ() {
        Audio2TextBtnView audio2TextBtnView = this.d;
        if (audio2TextBtnView != null) {
            audio2TextBtnView.LIZ();
            InterfaceC1394790mI6 interfaceC1394790mI6 = audio2TextBtnView.d;
            if (interfaceC1394790mI6 != null) {
                interfaceC1394790mI6.LIZIZ();
            }
        }
        AudioComposePageViewPager audioComposePageViewPager = this.c;
        if (audioComposePageViewPager != null) {
            audioComposePageViewPager.setCanScroll(true);
        }
        ToastUtil.centerToast("网络出错，转文字失败，请松手后重试");
    }

    public final void LJII() {
        C1618310s6c c1618310s6c = this.b.LJIIJJI;
        if (c1618310s6c == null) {
            C1618310s6c c1618310s6c2 = new C1618310s6c(this.b.LJJIJLIJ());
            this.h = c1618310s6c2;
            this.b.LJIIJJI = c1618310s6c2;
        } else {
            this.h = c1618310s6c;
        }
        this.d = (Audio2TextBtnView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ct6);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._0aq_res_0x7f0aab80);
        Audio2TextBtnView audio2TextBtnView = this.d;
        if (audio2TextBtnView != null) {
            audio2TextBtnView.setListener(new InterfaceC1394790mI6() { // from class: X.0rDg
                @Override // X.InterfaceC1394790mI6
                public final void LIZIZ() {
                    this.LIZ.LJIIIIZZ();
                }

                @Override // X.InterfaceC1394790mI6
                public final void LIZ() {
                    if (!C197309121o.LIZIZ(this.LIZ.b.LJJIJL(), C1583280rC7.LIZ)) {
                        this.LIZ.b.LJJLIIIJJIZ(C1583280rC7.LIZIZ);
                        return;
                    }
                    DataCenter dataCenterLJJIJLIJ = this.LIZ.b.LJJIJLIJ();
                    if (dataCenterLJJIJLIJ != null && !C07NN.LIZLLL(dataCenterLJJIJLIJ).hg(PaidInteractEntry.CONTROL_ENTRY_COMMENT)) {
                        return;
                    }
                    AudioComposePageViewPager audioComposePageViewPager = this.LIZ.c;
                    if (audioComposePageViewPager != null) {
                        audioComposePageViewPager.setCanScroll(false);
                    }
                    TextView textView = this.LIZ.e;
                    if (textView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView);
                    }
                    this.LIZ.b.LJJIIZI(true);
                    this.LIZ.b.LJJII();
                    Audio2TextSectionController audio2TextSectionController = this.LIZ;
                    audio2TextSectionController.i = audio2TextSectionController.b.LJIILIIL()[0];
                    Audio2TextSectionController audio2TextSectionController2 = this.LIZ;
                    audio2TextSectionController2.j = audio2TextSectionController2.b.LJIILIIL()[1];
                    RxBus.LIZJ().LIZ(new C1529005rx());
                    MainThreadPostUtils.LIZJ((Runnable) this.LIZ.k.getValue(), 100L);
                }

                @Override // X.InterfaceC1394790mI6
                public final void LIZJ(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.LIZ.LJIIIIZZ();
                }
            });
        }
        Audio2TextBtnView audio2TextBtnView2 = this.d;
        if (audio2TextBtnView2 != null) {
            audio2TextBtnView2.setFocusable(true);
        }
        Audio2TextBtnView audio2TextBtnView3 = this.d;
        if (audio2TextBtnView3 != null) {
            audio2TextBtnView3.setClickable(true);
        }
        Audio2TextBtnView audio2TextBtnView4 = this.d;
        if (audio2TextBtnView4 != null) {
            audio2TextBtnView4.setLongClickable(true);
        }
        LiveAccessibilityHelper.LIZIZ(this.d, C1621630sBy.LJJIII(R.string.__res_0x7f118dba), true);
    }

    public final void LJIIIIZZ() {
        TextView textView = this.e;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        AudioComposePageViewPager audioComposePageViewPager = this.c;
        if (audioComposePageViewPager != null) {
            audioComposePageViewPager.setCanScroll(true);
        }
        this.b.LJJIIZI(false);
        this.b.LJJIIJZLJL();
        MainThreadPostUtils.LIZLLL((Runnable) this.k.getValue());
        MainThreadPostUtils.LIZLLL((Runnable) this.l.getValue());
        C1618310s6c c1618310s6c = this.h;
        if (c1618310s6c != null) {
            c1618310s6c.stopAsrAudio();
        }
        C1487450ohY c1487450ohY = C1487450ohY.LIZ;
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(new Pair("type", "move_up"));
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO c1448910nhO = C1448920nhP.LIZIZ;
        C1451820nm5 c1451820nm5 = new C1451820nm5();
        c1451820nm5.LIZLLL();
        c1487450ohY.LJFF("community", "audio_comment", mapMapOf, c1448910nhO, c1451820nm5);
    }

    @Override // X.InterfaceC1618280s6Z
    public final void LJFF(String result) {
        String str;
        Intrinsics.checkNotNullParameter(result, "result");
        AudioComposePageViewPager audioComposePageViewPager = this.c;
        if (audioComposePageViewPager != null) {
            audioComposePageViewPager.setCanScroll(true);
        }
        if (result.length() == 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_voice_pannel_transfer", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str, "result_empty")), IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1618280s6Z
    public final void LIZIZ(String result) {
        Integer num;
        Intrinsics.checkNotNullParameter(result, "result");
        EditText editText = this.b.LJIIIZ;
        if (editText != null) {
            try {
                editText.getEditableText().replace(this.i, this.j, result);
                if (this.b.LJJL()) {
                    num = 15;
                } else {
                    TokenCert tokenCert = C1583280rC7.LIZ;
                    num = C1583280rC7.LJI;
                }
                int length = this.i + result.length();
                Intrinsics.checkNotNull(num);
                this.j = RangesKt___RangesKt.coerceAtMost(length, num.intValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.aud68", "oauasrresrec3", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "onAudioAsrResultReceived error,startpos:" + this.i + ",endpos:" + this.j);
            }
        }
        this.f = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Audio2TextSectionController(View audioPanelView, AbstractC1582200rAN bridges, AudioComposePageViewPager audioComposePageViewPager) {
        super(audioPanelView, bridges);
        Intrinsics.checkNotNullParameter(audioPanelView, "audioPanelView");
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        this.c = audioComposePageViewPager;
        this.g = AnonymousClass0838.LIZ.getValue();
        C1575750qzy.LIZ.getValue().getClass();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS557S0200000_32(this, bridges, 42));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 44));
    }
}
