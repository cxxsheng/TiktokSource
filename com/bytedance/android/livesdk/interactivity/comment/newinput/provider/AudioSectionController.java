package com.bytedance.android.livesdk.interactivity.comment.newinput.provider;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C1584260rDh;
import X.C1618310s6c;
import X.InterfaceC1584320rDn;
import X.InterfaceC1618280s6Z;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.AudioSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioComposePageViewPager;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioRecordBtnView;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioRecordViewV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioWaveViewV3;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AudioSectionController extends AbstractC1581920r9v implements InterfaceC1618280s6Z {
    public final AudioComposePageViewPager c;
    public AudioRecordBtnView d;
    public TextView e;
    public AudioRecordViewV3 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public C1618310s6c k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6610m;
    public final C1584260rDh n;

    @Override // X.InterfaceC1618280s6Z
    public final void LIZIZ(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC1618280s6Z
    public final void LJ() {
    }

    @Override // X.InterfaceC1618280s6Z
    public final void LJFF(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC1618280s6Z
    public final void LIZ(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        short[] sArr = new short[data.length / 2];
        ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
        AudioRecordViewV3 audioRecordViewV3 = this.f;
        if (audioRecordViewV3 != null) {
            AudioWaveViewV3 audioWaveViewV3 = audioRecordViewV3.c;
            audioWaveViewV3.getClass();
            audioWaveViewV3.c = sArr;
        }
    }

    @Override // X.InterfaceC1618280s6Z
    public final void LIZLLL(long j, String str) {
        this.b.LJJLIIIJL(j, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0rDh] */
    public AudioSectionController(View audioPanelView, final AbstractC1582200rAN bridges, AudioComposePageViewPager audioComposePageViewPager) {
        super(audioPanelView, bridges);
        Intrinsics.checkNotNullParameter(audioPanelView, "audioPanelView");
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        this.c = audioComposePageViewPager;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS557S0200000_32(this, bridges, 43));
        this.f6610m = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 249));
        this.n = new InterfaceC1584320rDn() { // from class: X.0rDh
            @Override // X.InterfaceC1584320rDn
            public final void LIZ() {
                C1487450ohY c1487450ohY = C1487450ohY.LIZ;
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(new Pair("type", "count_finish"));
                InterfaceC1448940nhR.LIZ.getClass();
                C1448910nhO c1448910nhO = C1448920nhP.LIZIZ;
                C1451820nm5 c1451820nm5 = new C1451820nm5();
                c1451820nm5.LIZLLL();
                c1487450ohY.LJFF("community", "audio_comment", mapMapOf, c1448910nhO, c1451820nm5);
                AudioSectionController audioSectionController = this.LIZ;
                audioSectionController.j = true;
                audioSectionController.h = false;
                if (audioSectionController.g) {
                    C1618310s6c c1618310s6c = audioSectionController.k;
                    if (c1618310s6c != null) {
                        c1618310s6c.stopRecordAudio(false, true);
                    }
                    UIUtils.setViewVisibility(this.LIZ.f, 8);
                } else {
                    C1618310s6c c1618310s6c2 = audioSectionController.k;
                    if (c1618310s6c2 != null) {
                        c1618310s6c2.stopRecordAudio(true, false);
                    }
                    UIUtils.setViewVisibility(this.LIZ.f, 8);
                }
                AudioRecordBtnView audioRecordBtnView = this.LIZ.d;
                if (audioRecordBtnView != null) {
                    audioRecordBtnView.LIZ();
                }
                AudioRecordViewV3 audioRecordViewV3 = this.LIZ.f;
                if (audioRecordViewV3 != null) {
                    audioRecordViewV3.LIZIZ();
                }
                AudioComposePageViewPager audioComposePageViewPager2 = this.LIZ.c;
                if (audioComposePageViewPager2 != null) {
                    audioComposePageViewPager2.setCanScroll(true);
                }
                TextView textView = this.LIZ.e;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView);
                }
                bridges.LJJIIZ(false);
                bridges.LJJIIZI(false);
                bridges.LJJIIJZLJL();
                UIUtils.setViewVisibility(this.LIZ.f, 8);
                ToastUtil.centerToast(R.string.__res_0x7f11905a);
            }
        };
    }
}
