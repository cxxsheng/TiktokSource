package X;

import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.services.share_story.new_arch.NonCompileShareTasker;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.ugc.aweme.creation.base.TextExtra;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LAA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LAA {
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0LAC] */
    public static final C0LAC LIZ(final ShareDataInput shareDataInput) {
        Intrinsics.checkNotNullParameter(shareDataInput, "shareDataInput");
        boolean zIsDegradeTask = shareDataInput.isDegradeTask();
        final WaveNode waveNode = new WaveNode("REMOTE_AUTH", AFLambdaS309S0000000_12.get$arr$(421));
        final WaveNode waveNode2 = new WaveNode("AUTH_KEY", AFLambdaS309S0000000_12.get$arr$(417));
        final WaveNode waveNode3 = new WaveNode("DATA_PROCESS", AFLambdaS309S0000000_12.get$arr$(420));
        WaveNode waveNode4 = new WaveNode("SHARE_COVER_GENERATE", AFLambdaS309S0000000_12.get$arr$(418));
        WaveNode waveNode5 = new WaveNode("SHARE_COVER_UPLOAD", AFLambdaS309S0000000_12.get$arr$(419));
        WaveNode waveNode6 = new WaveNode("WAIT_CLICK_SHARE", AFLambdaS309S0000000_12.get$arr$(423));
        WaveNode waveNode7 = new WaveNode("START_SHARE", AFLambdaS309S0000000_12.get$arr$(422));
        if (zIsDegradeTask) {
            waveNode4.LIZ(waveNode, waveNode2, waveNode3);
            waveNode6.LIZ(waveNode4);
            waveNode7.LIZ(waveNode6);
        } else {
            waveNode4.LIZ(waveNode, waveNode2, waveNode3);
            waveNode5.LIZ(waveNode4);
            waveNode6.LIZ(waveNode5);
            waveNode7.LIZ(waveNode6);
        }
        final ShareDataOutput shareDataOutput = new ShareDataOutput();
        final C542050L7o c542050L7o = new C542050L7o();
        return new NonCompileShareTasker(waveNode, waveNode2, waveNode3, c542050L7o, shareDataInput, shareDataOutput) { // from class: X.0LAC
            public final WaveNet LIZ;
            public final /* synthetic */ C542050L7o LIZIZ;

            @Override // com.ss.android.ugc.aweme.services.share_story.new_arch.NonCompileShareTasker
            public final void cancel() {
                this.LIZ.LIZIZ(null);
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.new_arch.NonCompileShareTasker
            public final void startPreWork() {
                this.LIZ.LJII();
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.new_arch.NonCompileShareTasker
            public final void publish(String input, List<? extends TextExtra> list) {
                Intrinsics.checkNotNullParameter(input, "input");
                C542050L7o c542050L7o2 = this.LIZIZ;
                synchronized (c542050L7o2) {
                    c542050L7o2.LIZ = input;
                    ((ArrayList) c542050L7o2.LIZIZ).clear();
                    if (list != null) {
                        ((ArrayList) c542050L7o2.LIZIZ).addAll(list);
                    }
                    if (!((ArrayList) c542050L7o2.LIZJ).isEmpty()) {
                        Iterator it = ((ArrayList) c542050L7o2.LIZJ).iterator();
                        while (it.hasNext()) {
                            ((Function2) it.next()).invoke(input, list);
                        }
                    }
                }
            }

            {
                this.LIZIZ = c542050L7o;
                C1I4T c1i4t = new C1I4T("share_non_compile_pre_publish", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode, waveNode2, waveNode3}, 3));
                ArrayList arrayList = (ArrayList) c1i4t.LIZ;
                arrayList.add(c542050L7o);
                arrayList.add(shareDataInput);
                arrayList.add(shareDataOutput);
                this.LIZ = c1i4t.LIZ();
            }
        };
    }

    public static final void LIZIZ(String str, String str2, String task, String str3, boolean z) {
        boolean z2;
        String str4;
        Intrinsics.checkNotNullParameter(task, "task");
        int i = C1G59.LIZ;
        C1G5C c1g5cLIZ = C1G59.LIZ(Long.valueOf(System.currentTimeMillis()), "转发", "生产侧");
        if (c1g5cLIZ != null) {
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                c1g5cLIZ.setAttribute("creationId", str2);
            }
            if (str == null) {
                str4 = "异常aid";
            } else {
                str4 = str;
            }
            c1g5cLIZ.setAttribute("aid", str4);
            C1G5C c1g5cLIZIZ = C1G59.LIZIZ("预转发", task, c1g5cLIZ, System.currentTimeMillis());
            if (c1g5cLIZIZ != null) {
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    c1g5cLIZ.setAttribute("creationId", str2);
                }
                if (str == null) {
                    str = "异常aid";
                }
                c1g5cLIZIZ.setAttribute("aid", str);
                if (z) {
                    if (str3 == null) {
                        str3 = "未知异常";
                    }
                    C1G59.LJIIJJI(c1g5cLIZIZ, str3, Long.valueOf(System.currentTimeMillis()));
                } else {
                    c1g5cLIZIZ.LIZIZ(str3);
                    C1G59.LJIIJ(c1g5cLIZIZ, Long.valueOf(System.currentTimeMillis()));
                }
            }
            C1G59.LJIIJ(c1g5cLIZ, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
