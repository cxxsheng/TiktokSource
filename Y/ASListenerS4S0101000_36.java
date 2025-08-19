package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ASListenerS4S0101000_36 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS4S0101000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS4S0101000_36 aSListenerS4S0101000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((GenericEffectCategoryFragment) aSListenerS4S0101000_36.l0).vV().LIZLLL.LJIIIZ) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Fresco.getImagePipeline().pause();
                    }
                } else if (aSListenerS4S0101000_36.i1 == 2) {
                    Fresco.getImagePipeline().pause();
                } else if (Fresco.getImagePipeline().isPaused()) {
                    Fresco.getImagePipeline().resume();
                }
            } else if (Fresco.getImagePipeline().isPaused()) {
                Fresco.getImagePipeline().resume();
            }
        }
        aSListenerS4S0101000_36.i1 = i;
        if (i == 0) {
            GenericEffectCategoryFragment genericEffectCategoryFragment = (GenericEffectCategoryFragment) aSListenerS4S0101000_36.l0;
            if (genericEffectCategoryFragment.p) {
                genericEffectCategoryFragment.p = false;
                return;
            }
            return;
        }
        if (1 != i) {
            return;
        }
        ((GenericEffectCategoryFragment) aSListenerS4S0101000_36.l0).p = true;
    }

    public static final void onScrollStateChanged$2(ASListenerS4S0101000_36 aSListenerS4S0101000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((StickerCategoryFragment) aSListenerS4S0101000_36.l0).getRequiredDependency().LJFF.LJIIIZ) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Fresco.getImagePipeline().pause();
                    }
                } else if (aSListenerS4S0101000_36.i1 == 2) {
                    Fresco.getImagePipeline().pause();
                } else if (Fresco.getImagePipeline().isPaused()) {
                    Fresco.getImagePipeline().resume();
                }
            } else if (Fresco.getImagePipeline().isPaused()) {
                Fresco.getImagePipeline().resume();
            }
        }
        aSListenerS4S0101000_36.i1 = i;
        if (i == 0) {
            StickerCategoryFragment stickerCategoryFragment = (StickerCategoryFragment) aSListenerS4S0101000_36.l0;
            if (stickerCategoryFragment.p) {
                stickerCategoryFragment.p = false;
                return;
            }
            return;
        }
        if (1 != i) {
            return;
        }
        ((StickerCategoryFragment) aSListenerS4S0101000_36.l0).p = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[LOOP:0: B:7:0x0026->B:9:0x002c, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrollStateChanged$0(Y.ASListenerS4S0101000_36 r6, androidx.recyclerview.widget.RecyclerView r7, int r8) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS4S0101000_36.onScrollStateChanged$0(Y.ASListenerS4S0101000_36, androidx.recyclerview.widget.RecyclerView, int):void");
    }

    public static final void onScrolled$1(ASListenerS4S0101000_36 aSListenerS4S0101000_36, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        GenericEffectCategoryFragment genericEffectCategoryFragment = (GenericEffectCategoryFragment) aSListenerS4S0101000_36.l0;
        if (genericEffectCategoryFragment.p) {
            genericEffectCategoryFragment.GV();
        }
    }

    public static final void onScrolled$2(ASListenerS4S0101000_36 aSListenerS4S0101000_36, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        StickerCategoryFragment stickerCategoryFragment = (StickerCategoryFragment) aSListenerS4S0101000_36.l0;
        if (stickerCategoryFragment.p) {
            stickerCategoryFragment.EV();
        }
    }

    public static final void onScrolled$0(ASListenerS4S0101000_36 aSListenerS4S0101000_36, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        aSListenerS4S0101000_36.i1 = Math.max(aSListenerS4S0101000_36.i1, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImLog_Perf scroll dy = ");
        sb.append(i2);
        IMLog.LIZ(StringBuilderCache.release(sb));
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJIIIIZZ("scroll_max_dy", String.valueOf(aSListenerS4S0101000_36.i1));
        Iterator<T> it = ((SessionListUI) aSListenerS4S0101000_36.l0).externalScrollListeners.iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrolled(recyclerView, i, i2);
        }
    }
}
