package X;

import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeExpirationLinkedList;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeLinkedList;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.TraitData;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.14Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20293214Lv {
    public boolean LIZ;
    public Boolean LIZJ;
    public C2FeedCommonCacheManager LJFF;
    public boolean LJIIIZ;
    public Object LJIILJJIL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public boolean LJIL;
    public int LJJ;
    public int LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public String LIZIZ = "";
    public String LIZLLL = "";
    public final FixSizeExpirationLinkedList<C554140LhZ> LJ = new FixSizeExpirationLinkedList<>(10, 7200000);
    public final FixSizeExpirationLinkedList<C554140LhZ> LJI = new FixSizeExpirationLinkedList<>(10, 7200000);
    public long LJII = -1;
    public final FixSizeLinkedList<String> LJIIIIZZ = new FixSizeLinkedList<>(10);
    public final FixSizeLinkedList<String> LJIIJ = new FixSizeLinkedList<>(10);
    public final Set<String> LJIIJJI = new LinkedHashSet();
    public final HashMap<String, Long> LJIIL = new HashMap<>();
    public final RenamedLruCache<String, TraitData> LJIILIIL = new RenamedLruCache<>(50);
    public int LJIILL = -1;
    public String LJIJI = "";
    public String LJIJJ = "";
    public String LJIJJLI = "";
}
