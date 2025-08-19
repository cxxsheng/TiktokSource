package X;

import com.bytedance.android.livesdk.ktvapi.KtvConflictScene;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0PZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651250PZo {
    public static final Map<KtvConflictScene, List<C0PWH>> LIZ;

    static {
        KtvConflictScene ktvConflictScene = KtvConflictScene.SCENE_ANCHOR_GAME;
        KtvConflictScene ktvConflictScene2 = KtvConflictScene.SCENE_KSONG;
        KtvConflictScene ktvConflictScene3 = KtvConflictScene.SCENE_SOUND_EFFECT;
        KtvConflictScene ktvConflictScene4 = KtvConflictScene.SCENE_KTV;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(ktvConflictScene, CollectionsKt__CollectionsJVMKt.listOf(new C0PWH(ktvConflictScene2, 0))), TuplesKt.to(ktvConflictScene3, CollectionsKt__CollectionsKt.listOf((Object[]) new C0PWH[]{new C0PWH(ktvConflictScene2, R.string.__res_0x7f11afbf), new C0PWH(ktvConflictScene4, R.string.__res_0x7f119ed2), new C0PWH(KtvConflictScene.SCENE_KTV_CHORUS, R.string.__res_0x7f11937d)})), TuplesKt.to(ktvConflictScene2, CollectionsKt__CollectionsKt.listOf((Object[]) new C0PWH[]{new C0PWH(ktvConflictScene, R.string.__res_0x7f119f20), new C0PWH(ktvConflictScene3, R.string.__res_0x7f119e1a), new C0PWH(ktvConflictScene4, 0)})), TuplesKt.to(KtvConflictScene.SCENE_INTERACTIVE_SONG, CollectionsKt__CollectionsJVMKt.listOf(new C0PWH(ktvConflictScene4, 0))), TuplesKt.to(ktvConflictScene4, CollectionsKt__CollectionsJVMKt.listOf(new C0PWH(ktvConflictScene3, R.string.__res_0x7f119ed1))), TuplesKt.to(KtvConflictScene.SCENE_PAUSE_LIVE, CollectionsKt__CollectionsKt.listOf((Object[]) new C0PWH[]{new C0PWH(ktvConflictScene2, R.string.__res_0x7f1191b6), new C0PWH(ktvConflictScene4, R.string.__res_0x7f1191b7)})), TuplesKt.to(KtvConflictScene.SCENE_WGAME, CollectionsKt__CollectionsKt.listOf((Object[]) new C0PWH[]{new C0PWH(ktvConflictScene2, R.string.__res_0x7f1197e8), new C0PWH(ktvConflictScene4, R.string.__res_0x7f1197e9)})));
    }
}
