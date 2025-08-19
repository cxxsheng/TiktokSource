package X;

import android.content.Context;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$1;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$10;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$2;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$3;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$4;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$5;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$6;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$7;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$8;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$9;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340970ktI implements InterfaceC1340670kso<C1341050ktQ> {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC1340670kso
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZ(InterfaceC1340110kru client, C1341050ktQ collectData, Function0<Unit> allow, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> notAllow) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(allow, "allow");
        Intrinsics.checkNotNullParameter(notAllow, "notAllow");
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Function4[]{new AwemeCollectAllowChecker$getCheckFunctions$1(this), new AwemeCollectAllowChecker$getCheckFunctions$2(this), new AwemeCollectAllowChecker$getCheckFunctions$3(this), new AwemeCollectAllowChecker$getCheckFunctions$4(this), new AwemeCollectAllowChecker$getCheckFunctions$5(this), new AwemeCollectAllowChecker$getCheckFunctions$6(this), new AwemeCollectAllowChecker$getCheckFunctions$7(this), new AwemeCollectAllowChecker$getCheckFunctions$8(this), new AwemeCollectAllowChecker$getCheckFunctions$9(this), new AwemeCollectAllowChecker$getCheckFunctions$10(this)}).iterator();
        while (it.hasNext()) {
            if (!((Boolean) ((Function4) it.next()).invoke(client, collectData, allow, notAllow)).booleanValue()) {
                return;
            }
        }
        allow.invoke();
    }
}
