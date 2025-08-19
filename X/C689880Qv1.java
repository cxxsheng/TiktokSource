package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.teen.TeenRecordActivity;
import com.ss.android.ugc.aweme.teen.router.TeenRecordEditNextAction;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689880Qv1 {
    public static AwemeRecordControlComponent LIZ(final ObjectContainer diContainer, ShortVideoContext context) {
        C0R5G c695070R8c;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        final InterfaceC690560Qw7 interfaceC690560Qw7 = (InterfaceC690560Qw7) diContainer.LJII(null, InterfaceC690560Qw7.class);
        Object objLJII = diContainer.LJII(null, FragmentActivity.class);
        final AwemeRecordControlComponent awemeRecordControlComponent = new AwemeRecordControlComponent(new ALambdaS94S0400000_16(interfaceC690560Qw7, (InterfaceC690560Qw7) diContainer.LJII(null, ShortVideoContext.class), (ShortVideoContext) null, (Function1<? super C0R5U, Unit>) diContainer, (ObjectContainer) 24), diContainer);
        if (C692320Qyx.LIZ() && (objLJII instanceof TeenRecordActivity)) {
            c695070R8c = new TeenRecordEditNextAction(diContainer);
        } else {
            c695070R8c = new C695070R8c(interfaceC690560Qw7, awemeRecordControlComponent, diContainer);
        }
        awemeRecordControlComponent.Rf1(C684430QmE.class, c695070R8c);
        awemeRecordControlComponent.Rf1(C689890Qv2.class, new C695070R8c(interfaceC690560Qw7, awemeRecordControlComponent, diContainer) { // from class: X.0R7o
            @Override // X.C695070R8c, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.C695070R8c, X.C0R5G
            public final void LIZIZ(C0R5P event) {
                Intrinsics.checkNotNullParameter(event, "event");
                ShortVideoContext shortVideoContext = this.i;
                EditorMobHelper.LIZJ(shortVideoContext.F, shortVideoContext.getEditReportModel().getShootWay(), this.i.getEditReportModel().getContentType(), "multi_segment_shoot");
                this.l = event.LIZ;
                C0R5J c0r5j = event.LIZIZ;
                if (this.b.Yk1()) {
                    this.h.getClass();
                    C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "InfiniGoNextFactoryFactory", "doGoNext has already go next");
                    if (c0r5j != null) {
                        c0r5j.LIZ(-1);
                        return;
                    }
                    return;
                }
                long jLJFF = C0RE4.LJFF(this.i.U6);
                if (LJI() || (jLJFF > 0 && this.i.LJII() < jLJFF)) {
                    if (jLJFF > 0) {
                        FragmentActivity fragmentActivity = this.d;
                        String string = fragmentActivity.getString(R.string.__res_0x7f1121f4);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(jLJFF / 1000)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        CreativeStyleToastFactory.LIZJ(fragmentActivity, str);
                    } else if (this.i.LJJIL() || !this.i.LJLLLL()) {
                        FragmentActivity fragmentActivity2 = this.d;
                        CreativeStyleToastFactory.LIZJ(fragmentActivity2, fragmentActivity2.getString(R.string.__res_0x7f11b778));
                    }
                    this.h.W0(false);
                    RuntimeBehaviorManager.LJ("record_error", "3", "is short", 8);
                    this.h.getClass();
                    C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "InfiniGoNextFactoryFactory", "doGoNext tooShort");
                    return;
                }
                Iterator it = ((ArrayList) this.f2061m).iterator();
                while (it.hasNext()) {
                    InterfaceC694960R7r interfaceC694960R7r = (InterfaceC694960R7r) it.next();
                    if (interfaceC694960R7r.LIZ(event)) {
                        this.h.W0(false);
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doGoNext intercepted by:");
                        sb.append(interfaceC694960R7r.getClass().getName());
                        C1G59.LJIILJJIL(c1339120kqJ, "InfiniGoNextFactoryFactory", StringBuilderCache.release(sb));
                        if (c0r5j != null) {
                            c0r5j.LIZ(-6);
                            return;
                        }
                        return;
                    }
                }
                this.b.Zk1("InfiniGoNextFactoryFactory#goEditActivity", true);
                this.c = System.currentTimeMillis();
                if (c0r5j == null) {
                    return;
                }
                c0r5j.LIZ(1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC690560Qw7, awemeRecordControlComponent, diContainer);
                Intrinsics.checkNotNullParameter(interfaceC690560Qw7, "cameraLogicComponent");
                Intrinsics.checkNotNullParameter(awemeRecordControlComponent, "recordControlCoreComponent");
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            }
        });
        return awemeRecordControlComponent;
    }
}
