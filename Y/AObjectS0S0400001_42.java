package Y;

import X.AbstractC207701169g;
import X.C09BC;
import X.C0G0D;
import X.C1318760kJT;
import X.C169A;
import X.C169B;
import X.C169C;
import X.C169D;
import X.C169G;
import X.C207705169k;
import X.C21629519e6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.v2.goods.GoodsFeedAnchorV2;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public class AObjectS0S0400001_42 implements Observer {
    public final int $t;
    public float f4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS0S0400001_42 aObjectS0S0400001_42, Object obj) {
        Object obj2;
        C09BC c09bc = (C09BC) obj;
        if (c09bc == null || (obj2 = c09bc.LIZIZ) == null) {
            obj2 = null;
        }
        if (obj2 instanceof Float) {
            float fFloatValue = (((Number) obj2).floatValue() * ((Number) ((Ref.ObjectRef) aObjectS0S0400001_42.l0).element).floatValue()) / 100.0f;
            C169B c169b = (C169B) aObjectS0S0400001_42.l1;
            if (!c169b.F) {
                c169b.F = true;
                return;
            }
            if (C21629519e6.LJJJIL((Aweme) aObjectS0S0400001_42.l2)) {
                fFloatValue = C207705169k.LJIIL((Aweme) aObjectS0S0400001_42.l2, fFloatValue);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video progress ");
            sb.append(fFloatValue);
            sb.append(", target:");
            sb.append(aObjectS0S0400001_42.f4);
            ALog.d("Category-ExpandViewV2", StringBuilderCache.release(sb));
            if (fFloatValue < aObjectS0S0400001_42.f4 && !((C169B) aObjectS0S0400001_42.l1).G) {
                return;
            }
            C169B c169b2 = (C169B) aObjectS0S0400001_42.l1;
            c169b2.getClass();
            ThreadUtils.runOnUiThread(new C169C(c169b2));
            ((C1318760kJT) aObjectS0S0400001_42.l3).cl1("video_progress", aObjectS0S0400001_42);
            ((ArrayList) ((C169B) aObjectS0S0400001_42.l1).E).remove(aObjectS0S0400001_42);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS0S0400001_42 aObjectS0S0400001_42, Object obj) {
        Object obj2;
        C09BC c09bc = (C09BC) obj;
        if (c09bc == null || (obj2 = c09bc.LIZIZ) == null) {
            obj2 = null;
        }
        if (obj2 instanceof Float) {
            float fFloatValue = (((Number) obj2).floatValue() * ((Number) ((Ref.ObjectRef) aObjectS0S0400001_42.l0).element).floatValue()) / 100.0f;
            GoodsFeedAnchorV2 goodsFeedAnchorV2 = (GoodsFeedAnchorV2) aObjectS0S0400001_42.l1;
            if (!goodsFeedAnchorV2.H) {
                goodsFeedAnchorV2.H = true;
                return;
            }
            if (C21629519e6.LJJJIL((Aweme) aObjectS0S0400001_42.l2)) {
                fFloatValue = C207705169k.LJIIL((Aweme) aObjectS0S0400001_42.l2, fFloatValue);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video progress ");
            sb.append(fFloatValue);
            sb.append(", target:");
            sb.append(aObjectS0S0400001_42.f4);
            ALog.d("Goods-ExpandViewV2", StringBuilderCache.release(sb));
            if (fFloatValue < aObjectS0S0400001_42.f4 && !((GoodsFeedAnchorV2) aObjectS0S0400001_42.l1).I) {
                return;
            }
            GoodsFeedAnchorV2 goodsFeedAnchorV22 = (GoodsFeedAnchorV2) aObjectS0S0400001_42.l1;
            goodsFeedAnchorV22.getClass();
            ThreadUtils.runOnUiThread(new C169D(goodsFeedAnchorV22));
            ((C1318760kJT) aObjectS0S0400001_42.l3).cl1("video_progress", aObjectS0S0400001_42);
            ((ArrayList) ((GoodsFeedAnchorV2) aObjectS0S0400001_42.l1).G).remove(aObjectS0S0400001_42);
        }
    }

    public static final void onChanged$2(AObjectS0S0400001_42 aObjectS0S0400001_42, Object obj) {
        Object obj2;
        C09BC c09bc = (C09BC) obj;
        if (c09bc == null || (obj2 = c09bc.LIZIZ) == null) {
            obj2 = null;
        }
        if (obj2 instanceof Float) {
            float fFloatValue = (((Number) obj2).floatValue() * ((Integer) aObjectS0S0400001_42.l0).intValue()) / 100.0f;
            C169A c169a = (C169A) aObjectS0S0400001_42.l1;
            if (!c169a.H) {
                c169a.H = true;
                return;
            }
            if (C21629519e6.LJJJIL((Aweme) aObjectS0S0400001_42.l2)) {
                fFloatValue = C207705169k.LJIIL((Aweme) aObjectS0S0400001_42.l2, fFloatValue);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video progress ");
            sb.append(fFloatValue);
            sb.append(", target:");
            sb.append(aObjectS0S0400001_42.f4);
            ALog.d("Poi-ExpandViewV2", StringBuilderCache.release(sb));
            if (fFloatValue < aObjectS0S0400001_42.f4 && !((C169A) aObjectS0S0400001_42.l1).I) {
                return;
            }
            C169A c169a2 = (C169A) aObjectS0S0400001_42.l1;
            c169a2.getClass();
            ThreadUtils.runOnUiThread(new C169G(c169a2));
            ((C1318760kJT) aObjectS0S0400001_42.l3).cl1("video_progress", aObjectS0S0400001_42);
            ((ArrayList) ((C169A) aObjectS0S0400001_42.l1).G).remove(aObjectS0S0400001_42);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$3(AObjectS0S0400001_42 aObjectS0S0400001_42, Object obj) {
        Object obj2;
        C09BC c09bc = (C09BC) obj;
        Integer numValueOf = null;
        if (c09bc == null || (obj2 = c09bc.LIZIZ) == null) {
            obj2 = null;
        }
        if (obj2 instanceof Float) {
            float fFloatValue = (((Number) obj2).floatValue() * ((Number) ((Ref.ObjectRef) aObjectS0S0400001_42.l0).element).floatValue()) / 100.0f;
            AbstractC207701169g abstractC207701169g = (AbstractC207701169g) aObjectS0S0400001_42.l1;
            if (!abstractC207701169g.f) {
                abstractC207701169g.f = true;
                return;
            }
            if (C21629519e6.LJJJIL((Aweme) aObjectS0S0400001_42.l2)) {
                AbstractC207701169g abstractC207701169g2 = (AbstractC207701169g) aObjectS0S0400001_42.l1;
                Aweme aweme = (Aweme) aObjectS0S0400001_42.l2;
                abstractC207701169g2.getClass();
                ImageAlbumMusicInfo imageAlbumMusicInfo = aweme.imageAlbumMusicInfo;
                if (imageAlbumMusicInfo != null) {
                    numValueOf = Integer.valueOf(imageAlbumMusicInfo.beginTime);
                }
                float fLJI = fFloatValue - C0G0D.LJI(numValueOf);
                if (fLJI > 0.0f) {
                    fFloatValue = fLJI;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video progress ");
            sb.append(fFloatValue);
            sb.append(", target:");
            sb.append(aObjectS0S0400001_42.f4);
            ALog.d("ExpandView", StringBuilderCache.release(sb));
            if (fFloatValue < aObjectS0S0400001_42.f4 && !((AbstractC207701169g) aObjectS0S0400001_42.l1).e) {
                return;
            }
            ((AbstractC207701169g) aObjectS0S0400001_42.l1).LIZLLL(0L);
            ((C1318760kJT) aObjectS0S0400001_42.l3).cl1("video_progress", aObjectS0S0400001_42);
            ((ArrayList) ((AbstractC207701169g) aObjectS0S0400001_42.l1).i).remove(aObjectS0S0400001_42);
        }
    }

    public AObjectS0S0400001_42(Object obj, Object obj2, Object obj3, float f, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.f4 = f;
        this.l3 = obj4;
    }
}
