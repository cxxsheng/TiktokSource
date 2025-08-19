package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.197N, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C197N extends AbstractC1330370kcC implements Observer<C09BC> {
    public Aweme h;
    public VideoCommentPageParam i;

    public void LJJ() {
    }

    @Override // X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean LJJI() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final Aweme LJIJI() {
        Aweme aweme = this.h;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    public final String LJIJJ() {
        if (this.i != null) {
            return LJIJJLI().getEventType();
        }
        return "";
    }

    public final VideoCommentPageParam LJIJJLI() {
        VideoCommentPageParam videoCommentPageParam = this.i;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @Override // X.AbstractC1330370kcC
    public void onDestroy() {
        super.onDestroy();
        this.d.dl1(this);
    }

    @Override // X.AbstractC1330370kcC
    public void onCreate() {
        super.onCreate();
        LJJ();
        C1318760kJT c1318760kJT = this.d;
        c1318760kJT.al1("comment_visible", this, true);
        c1318760kJT.al1("comment_aweme_and_params", this, true);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public void onChanged(C09BC c09bc) {
        Aweme aweme;
        VideoCommentPageParam videoCommentPageParam;
        if (c09bc == null) {
            return;
        }
        String str = c09bc.LIZ;
        int iHashCode = str.hashCode();
        Object obj = null;
        if (iHashCode != 278836882) {
            if (iHashCode == 2016314694 && str.equals("comment_aweme_and_params")) {
                Object obj2 = c09bc.LIZIZ;
                if (obj2 == null) {
                    obj2 = null;
                }
                Pair pair = (Pair) obj2;
                if (pair != null && (aweme = (Aweme) pair.getFirst()) != null) {
                    this.h = aweme;
                    Object obj3 = c09bc.LIZIZ;
                    if (obj3 != null) {
                        obj = obj3;
                    }
                    Pair pair2 = (Pair) obj;
                    if (pair2 != null && (videoCommentPageParam = (VideoCommentPageParam) pair2.getSecond()) != null) {
                        this.i = videoCommentPageParam;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!str.equals("comment_visible")) {
            return;
        }
        Object obj4 = c09bc.LIZIZ;
        if (obj4 != null) {
            obj = obj4;
        }
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            return;
        }
        bool.booleanValue();
    }
}
