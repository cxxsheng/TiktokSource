package X;

import android.database.Cursor;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lrn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560480Lrn extends MediaChooseViewHolder2 {
    public static final /* synthetic */ int q = 0;
    public DmtTextView p;

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2, X.C574150MXa
    public final void k2() {
        this.n = true;
        super.k2();
        Object objH2 = h2(R.id.yxz);
        Intrinsics.checkNotNullExpressionValue(objH2, "findViewById(...)");
        this.p = (DmtTextView) objH2;
    }

    public final String w2(long j) {
        if (j > 9) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('0');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C560480Lrn(View itemView, MediaChooseViewModel2 vm) {
        super(itemView, vm);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vm, "vm");
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2
    public final void l2(MediaModel data, int i, int i2, Cursor cursor, int i3) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isVideo()) {
            super.l2(data, i, i2, cursor, i3);
            if (data.getDuration() >= 0) {
                long duration = data.getDuration() / 1000;
                long j = 3600;
                long j2 = duration / j;
                long j3 = duration - (j * j2);
                long j4 = 60;
                long j5 = j3 / j4;
                long j6 = j3 - (j4 * j5);
                if (j6 <= 0) {
                    j6 = 1;
                }
                String strRelease = "";
                if (j2 > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(w2(j2));
                    sb.append(':');
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(w2(j5));
                sb2.append(':');
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append(w2(j6));
                String strRelease3 = StringBuilderCache.release(sb3);
                DmtTextView dmtTextView = this.p;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                    dmtTextView = null;
                }
                dmtTextView.setText(strRelease3);
            }
            RemoteImageView view = o2();
            C560640Ls3 c560640Ls3 = new C560640Ls3(i3, this.a.f.getStartClickTime(), this.a.i, this.a.f.getScene(), "im_album", C560480Lrn.class.getSimpleName());
            Intrinsics.checkNotNullParameter(view, "view");
            MediaHelper.INSTANCE.getClass();
            MediaHelper.LIZIZ(view, data, i, i2, c560640Ls3);
            this.a.i = false;
            if (MediaChooseViewModel2.xl1(data)) {
                View view2 = this.k;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = this.k;
                if (view3 != null) {
                    view3.setBackgroundResource(R.color.__res_0x7f060183);
                }
                View view4 = this.k;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
            }
        }
    }
}
