package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917970ztw {
    public C1918000ztz LIZ;

    public final void LIZ(FragmentActivity fragmentActivity, C1015800cQp btmItemBuilder) {
        final String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(btmItemBuilder, "btmItemBuilder");
        C1918000ztz c1918000ztz = this.LIZ;
        if (c1918000ztz != null && !c1918000ztz.LIZLLL) {
            c1918000ztz.LIZLLL = true;
            if (fragmentActivity == null || (intent = fragmentActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_calling_context")) == null) {
                stringExtra = "unknown";
            }
            final boolean z = c1918000ztz.LIZ;
            final String str = c1918000ztz.LIZIZ;
            final PoiStruct poiStruct = c1918000ztz.LJ;
            final PoiBundle poiBundle = c1918000ztz.LIZJ;
            final HashMap map = new HashMap();
            C1015820cQr.LIZ(map, btmItemBuilder);
            ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.167b
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:245:0x03d4  */
                /* JADX WARN: Removed duplicated region for block: B:283:0x045f  */
                /* JADX WARN: Removed duplicated region for block: B:286:0x046e  */
                /* JADX WARN: Removed duplicated region for block: B:289:0x047d  */
                /* JADX WARN: Removed duplicated region for block: B:292:0x0496  */
                /* JADX WARN: Removed duplicated region for block: B:295:0x04a0  */
                /* JADX WARN: Removed duplicated region for block: B:298:0x04aa  */
                /* JADX WARN: Removed duplicated region for block: B:301:0x04ee  */
                /* JADX WARN: Removed duplicated region for block: B:304:0x04f7  */
                /* JADX WARN: Removed duplicated region for block: B:319:0x0545  */
                /* JADX WARN: Removed duplicated region for block: B:325:0x0569  */
                /* JADX WARN: Removed duplicated region for block: B:326:0x056d  */
                /* JADX WARN: Removed duplicated region for block: B:327:0x0571  */
                /* JADX WARN: Removed duplicated region for block: B:328:0x0575  */
                /* JADX WARN: Removed duplicated region for block: B:329:0x0578  */
                /* JADX WARN: Removed duplicated region for block: B:330:0x057b  */
                /* JADX WARN: Removed duplicated region for block: B:358:0x05f5  */
                /* JADX WARN: Removed duplicated region for block: B:361:0x05ff  */
                /* JADX WARN: Removed duplicated region for block: B:364:0x0606  */
                /* JADX WARN: Removed duplicated region for block: B:368:0x0639 A[LOOP:0: B:366:0x0633->B:368:0x0639, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:369:0x064f  */
                /* JADX WARN: Removed duplicated region for block: B:372:0x065c  */
                /* JADX WARN: Removed duplicated region for block: B:375:0x069a  */
                /* JADX WARN: Removed duplicated region for block: B:384:0x06c6  */
                /* JADX WARN: Removed duplicated region for block: B:395:0x0711  */
                /* JADX WARN: Removed duplicated region for block: B:400:0x0724  */
                /* JADX WARN: Removed duplicated region for block: B:404:0x072f  */
                /* JADX WARN: Removed duplicated region for block: B:418:0x075a A[Catch: all -> 0x0791, LOOP:3: B:416:0x0754->B:418:0x075a, LOOP_END, TryCatch #1 {all -> 0x0791, blocks: (B:402:0x0729, B:405:0x0731, B:407:0x0736, B:409:0x073a, B:411:0x0740, B:413:0x0746, B:415:0x074c, B:416:0x0754, B:418:0x075a, B:419:0x076e, B:420:0x0772, B:422:0x0778, B:423:0x0789), top: B:522:0x0729 }] */
                /* JADX WARN: Removed duplicated region for block: B:422:0x0778 A[Catch: all -> 0x0791, LOOP:4: B:420:0x0772->B:422:0x0778, LOOP_END, TryCatch #1 {all -> 0x0791, blocks: (B:402:0x0729, B:405:0x0731, B:407:0x0736, B:409:0x073a, B:411:0x0740, B:413:0x0746, B:415:0x074c, B:416:0x0754, B:418:0x075a, B:419:0x076e, B:420:0x0772, B:422:0x0778, B:423:0x0789), top: B:522:0x0729 }] */
                /* JADX WARN: Removed duplicated region for block: B:429:0x07a5  */
                /* JADX WARN: Removed duplicated region for block: B:433:0x07b7  */
                /* JADX WARN: Removed duplicated region for block: B:436:0x07c0  */
                /* JADX WARN: Removed duplicated region for block: B:439:0x07c9  */
                /* JADX WARN: Removed duplicated region for block: B:442:0x07d0  */
                /* JADX WARN: Removed duplicated region for block: B:443:0x07d2  */
                /* JADX WARN: Removed duplicated region for block: B:448:0x07f6  */
                /* JADX WARN: Removed duplicated region for block: B:526:0x057e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 2373
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC207644167b.run():void");
                }
            });
        }
    }
}
