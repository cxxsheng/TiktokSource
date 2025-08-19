package X;

import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.OcrPileAvoidAB;
import com.ss.android.ugc.aweme.pile.CloudStrategyCreator;
import kotlin.jvm.internal.ALambdaS133S1000000_40;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14Gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20278814Gh {
    public static final RenamedLruCache<String, InterfaceC20278614Gf> LIZ = new RenamedLruCache<>(30);

    public static InterfaceC20279714Gq LIZ(int i, Aweme aweme) {
        String aid;
        String meta;
        if (!OcrPileAvoidAB.LIZ().getEnable() || (aid = aweme.getAid()) == null) {
            return null;
        }
        RenamedLruCache<String, InterfaceC20278614Gf> renamedLruCache = LIZ;
        InterfaceC20278614Gf interfaceC20278614Gf = renamedLruCache.get(aid);
        InterfaceC20278614Gf interfaceC20278614Gf2 = interfaceC20278614Gf;
        if (interfaceC20278614Gf == null) {
            CloudStrategyCreator cloudStrategyCreator = new CloudStrategyCreator(aweme);
            C20278914Gi c20278914Gi = new C20278914Gi();
            Video video = cloudStrategyCreator.LIZ.getVideo();
            if (video != null && (meta = video.getMeta()) != null) {
                C1295110jhK.LIZ(new ALambdaS133S1000000_40(meta, 3));
                if (StringsKt__StringsKt.contains$default((CharSequence) meta, (CharSequence) "galileo_vob_strategy", false, 2, (Object) null)) {
                    c20278914Gi.LIZ = cloudStrategyCreator.LIZIZ("galileo_vob_strategy", c20278914Gi);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) meta, (CharSequence) "galileo_texture_strategy", false, 2, (Object) null)) {
                    c20278914Gi.LIZIZ = cloudStrategyCreator.LIZIZ("galileo_texture_strategy", c20278914Gi);
                }
            }
            renamedLruCache.put(aid, c20278914Gi);
            interfaceC20278614Gf2 = c20278914Gi;
        }
        return interfaceC20278614Gf2.LIZIZ().get(Integer.valueOf(i));
    }
}
