package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;

/* renamed from: X.118I, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C118I {
    public static final C118G LJ;
    public static final C118G LJFF;
    public static final C118G LJI;
    public static final C118P LJII;

    @SerializedName("friend_feed_obd")
    public final C118G LIZ = LJ;

    @SerializedName("moment_feed_obd")
    public final C118G LIZIZ = LJFF;

    @SerializedName("story_published_obd")
    public final C118G LIZJ = LJI;

    @SerializedName("mate_request_obd")
    public final C118P LIZLLL = LJII;

    public final C118P LIZ() {
        return this.LIZLLL;
    }

    public final C118G LIZIZ() {
        return this.LIZ;
    }

    public final C118G LIZJ() {
        return this.LIZIZ;
    }

    public final C118G LIZLLL() {
        return this.LIZJ;
    }

    static {
        C118G c118g = new C118G();
        c118g.LJIIJJI("朋友关系升级了\n{social_brand}仅你的朋友可见");
        c118g.LJIIJ("成为朋友需要双方都确认\n只有朋友能看到彼此的 “{social_brand}”\n面向朋友，可以放心倾诉和表达");
        c118g.LJIILJJIL();
        c118g.LJIILIIL("成为朋友后可查看对方{social_brand}");
        c118g.LJIIL("密友已自动添加为朋友");
        c118g.LJIILL();
        c118g.LJIIIZ();
        c118g.LJIILLIIL();
        LJ = c118g;
        C118G c118g2 = new C118G();
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        c118g2.LJIIJJI(brandService.getString("朋友{social_brand}\n仅你的朋友可见", BrandService.LIZIZ));
        c118g2.LJIIJ("成为朋友需要双方都确认\n只有朋友能看到彼此的 “{social_brand}”\n面向朋友，可以放心倾诉和表达");
        c118g2.LJIILJJIL();
        c118g2.LJIILIIL("");
        c118g2.LJIIL("密友已自动添加为朋友");
        c118g2.LJIILL();
        c118g2.LJIIIZ();
        c118g2.LJIILLIIL();
        LJFF = c118g2;
        C118G c118g3 = new C118G();
        c118g3.LJIIJJI("朋友关系升级了\n{social_brand}仅你确认的朋友可见");
        c118g3.LJIIJ("成为朋友需要双方都确认\n你的朋友需要重新添加\n别让好朋友错过你的{social_brand}");
        c118g3.LJIILJJIL();
        c118g3.LJIILIIL("");
        c118g3.LJIIL("");
        c118g3.LJIILL();
        c118g3.LJIIIZ();
        c118g3.LJIILLIIL();
        LJI = c118g3;
        C118P c118p = new C118P();
        c118p.LJII();
        c118p.LJ();
        c118p.LJFF();
        c118p.LJI();
        LJII = c118p;
    }
}
