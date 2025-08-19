package X;

import android.content.Context;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$1;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$2;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$3;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$4;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$5;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$6;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$7;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$8;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectAllowChecker$getCheckFunctions$9;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340960ktH implements InterfaceC1340670kso<C0G0A> {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC1340670kso
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZ(InterfaceC1340110kru client, C0G0A collectData, Function0<Unit> allow, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> notAllow) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(allow, "allow");
        Intrinsics.checkNotNullParameter(notAllow, "notAllow");
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Function4[]{new MusicCardCollectAllowChecker$getCheckFunctions$1(this), new MusicCardCollectAllowChecker$getCheckFunctions$2(this), new MusicCardCollectAllowChecker$getCheckFunctions$3(this), new MusicCardCollectAllowChecker$getCheckFunctions$4(this), new MusicCardCollectAllowChecker$getCheckFunctions$5(this), new MusicCardCollectAllowChecker$getCheckFunctions$6(this), new MusicCardCollectAllowChecker$getCheckFunctions$7(this), new MusicCardCollectAllowChecker$getCheckFunctions$8(this), new MusicCardCollectAllowChecker$getCheckFunctions$9(this)}).iterator();
        while (it.hasNext()) {
            if (!((Boolean) ((Function4) it.next()).invoke(client, collectData, allow, notAllow)).booleanValue()) {
                return;
            }
        }
        allow.invoke();
    }
}
