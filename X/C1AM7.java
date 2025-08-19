package X;

import Y.ACListenerS43S0100000_6;
import Y.ADListenerS725S0100000_46;
import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AM7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AM7 {
    public C0S1H LIZ;
    public int LIZIZ;
    public VideoSegment LIZJ;
    public int LIZLLL;
    public List<? extends VideoSegment> LJ;
    public C1AMN LJFF;
    public InterfaceC679930Qey LJI;
    public Activity LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public boolean LJIIJ;
    public final HashSet<String> LJIIJJI = new HashSet<>();
    public final C1AM5 LJIIL;

    public C1AM7() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1AM5
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                C0S1H c0s1h;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i == 1001) {
                    C1AM7 c1am7 = this.r;
                    Object obj = msg.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) obj).floatValue();
                    if (fFloatValue >= 1.0f) {
                        VideoSegment videoSegment = c1am7.LIZJ;
                        if (videoSegment != null) {
                            Intrinsics.checkNotNull(videoSegment);
                            videoSegment.r = true;
                            HashSet<String> hashSet = c1am7.LJIIJJI;
                            VideoSegment videoSegment2 = c1am7.LIZJ;
                            Intrinsics.checkNotNull(videoSegment2);
                            hashSet.add(videoSegment2.LJI(false));
                        }
                        int i2 = c1am7.LIZIZ + 1;
                        c1am7.LIZIZ = i2;
                        c1am7.LJIIIZ = c1am7.LJIIIIZZ * i2;
                        List<? extends VideoSegment> list = c1am7.LJ;
                        Intrinsics.checkNotNull(list);
                        if (i2 >= list.size()) {
                            c1am7.LIZ(true, false, true);
                            return;
                        }
                        List<? extends VideoSegment> list2 = c1am7.LJ;
                        Intrinsics.checkNotNull(list2);
                        VideoSegment videoSegment3 = list2.get(c1am7.LIZIZ);
                        c1am7.LIZJ = videoSegment3;
                        if (videoSegment3 == null) {
                            c1am7.LIZ(false, false, false);
                            return;
                        }
                        Intrinsics.checkNotNull(videoSegment3);
                        int i3 = videoSegment3.a;
                        c1am7.LIZLLL = i3;
                        if (c1am7.LJIIJ || (c0s1h = c1am7.LIZ) == null) {
                            return;
                        }
                        c0s1h.LJJLIL(i3, new C1AMC(c1am7));
                        return;
                    }
                    float f = (fFloatValue * c1am7.LJIIIIZZ) + c1am7.LJIIIZ;
                    C1AMN c1amn = c1am7.LJFF;
                    if (c1amn != null) {
                        Intrinsics.checkNotNull(c1amn);
                        c1amn.LIZ();
                    }
                    int i4 = 100;
                    int i5 = (int) (f * 100);
                    if (i5 < 100) {
                        i4 = i5;
                    }
                    InterfaceC679930Qey interfaceC679930Qey = c1am7.LJI;
                    if (interfaceC679930Qey == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(interfaceC679930Qey);
                    if (!interfaceC679930Qey.isShowing()) {
                        return;
                    }
                    InterfaceC679930Qey interfaceC679930Qey2 = c1am7.LJI;
                    Intrinsics.checkNotNull(interfaceC679930Qey2);
                    interfaceC679930Qey2.T1(i4);
                    return;
                }
                if (i != 1002) {
                    return;
                }
                final C1AM7 c1am72 = this.r;
                Object obj2 = msg.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                if (((Float) obj2).floatValue() >= 1.0f) {
                    VideoSegment videoSegment4 = c1am72.LIZJ;
                    if (videoSegment4 != null) {
                        Intrinsics.checkNotNull(videoSegment4);
                        videoSegment4.r = true;
                    }
                    int i6 = c1am72.LIZIZ + 1;
                    c1am72.LIZIZ = i6;
                    List<? extends VideoSegment> list3 = c1am72.LJ;
                    Intrinsics.checkNotNull(list3);
                    if (i6 >= list3.size()) {
                        return;
                    }
                    List<? extends VideoSegment> list4 = c1am72.LJ;
                    Intrinsics.checkNotNull(list4);
                    VideoSegment videoSegment5 = list4.get(c1am72.LIZIZ);
                    c1am72.LIZJ = videoSegment5;
                    if (videoSegment5 == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(videoSegment5);
                    int i7 = videoSegment5.a;
                    c1am72.LIZLLL = i7;
                    C0S1H c0s1h2 = c1am72.LIZ;
                    if (c0s1h2 == null) {
                        return;
                    }
                    c0s1h2.LJJLIL(i7, new InterfaceC1114780f0T() { // from class: X.1AMD
                        @Override // X.InterfaceC1114780f0T
                        public final void onProgress(float f2) {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1002;
                            messageObtain.obj = Float.valueOf(f2);
                            sendMessage(messageObtain);
                        }
                    });
                    return;
                }
                c1am72.getClass();
            }
        };
        QmiHandler.setName2(transmitHandler, "StickPointGetVideoFrameManager_<init>_mainHandler");
        this.LJIIL = (C1AM5) transmitHandler;
    }

    public final void LIZIZ(FragmentActivity fragmentActivity) {
        this.LJII = fragmentActivity;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LIZLLL = true;
            String strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f118633);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = strLIZJ;
            c1883160yzn.LIZIZ = true;
            c1883160yzn.LJ = new ADListenerS725S0100000_46(this, 5);
            c1883160yzn.LJII = new ACListenerS43S0100000_6(this, 580);
            this.LJI = CreativeStyleProgressFactory.LIZ(fragmentActivity, 1307, creativeStyleProgressBuilder);
        }
    }

    public final void LIZ(boolean z, boolean z2, boolean z3) {
        InterfaceC679930Qey interfaceC679930Qey = this.LJI;
        if (interfaceC679930Qey != null) {
            Intrinsics.checkNotNull(interfaceC679930Qey);
            if (interfaceC679930Qey.isShowing()) {
                InterfaceC679930Qey interfaceC679930Qey2 = this.LJI;
                Intrinsics.checkNotNull(interfaceC679930Qey2);
                interfaceC679930Qey2.dismiss();
            }
        }
        C1AMN c1amn = this.LJFF;
        if (c1amn != null) {
            if (this.LJIIJ) {
                Intrinsics.checkNotNull(c1amn);
                c1amn.LIZIZ(false, z2, z3);
            } else {
                Intrinsics.checkNotNull(c1amn);
                c1amn.LIZIZ(z, z2, z3);
            }
        }
    }
}
