package X;

import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;

/* renamed from: X.0eDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084480eDb {
    public static boolean LIZ;
    public static final Set<String> LIZIZ;
    public static final Set<String> LIZJ;
    public static final Set<String> LIZLLL;
    public static final Set<String> LJ;

    static {
        ChannelKey channelKey = ChannelKey.copyLink;
        Set<String> of = SetsKt__SetsJVMKt.setOf(channelKey.getValue());
        LIZIZ = of;
        Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(of);
        mutableSet.add(channelKey.getValue());
        LIZJ = mutableSet;
        Set<String> mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(of);
        ChannelKey channelKey2 = ChannelKey.lunaDaily;
        mutableSet2.add(channelKey2.getValue());
        LIZLLL = mutableSet2;
        LJ = SetsKt__SetsJVMKt.setOf(channelKey2.getValue());
    }
}
