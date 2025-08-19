package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1049720dJX extends AbstractC1053660dPt {
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2854m;
    public boolean n;
    public boolean o;
    public int p;
    public String q;
    public CommentPublishScene r;
    public CommentMobParameters s;

    public abstract InputContent LIZIZ();

    public abstract String LIZJ();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1049720dJX(InterfaceC1048240dH9 pageOwner, FragmentActivity mActivity) {
        super(pageOwner, mActivity);
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.r = CommentPublishScene.UNKNOWN;
    }
}
