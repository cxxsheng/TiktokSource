package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.0YBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC874350YBq extends AbstractC874340YBp {
    public final Context h;

    public abstract void q2();

    public abstract String r2();

    public String s2() {
        return null;
    }

    public abstract boolean t2();

    public abstract void u2();

    public abstract void v2(float f);

    public abstract void w2();

    @Override // X.AbstractC874340YBp
    public int[] j2() {
        return C10K4.LIZ(201);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p2() {
        Video video;
        T t2 = this.a;
        if (t2 != 0 && (video = ((Aweme) t2).getVideo()) != null) {
            if (video.getResetCover() != null) {
                l2(video.getResetCover(), "AbsCellViewHolder");
                return;
            }
            if (video.getIntelligentCover() != null && !CollectionUtils.isEmpty(video.getIntelligentCover().getUrlList()) && !TextUtils.isEmpty(video.getIntelligentCover().getUrlList().get(0))) {
                l2(video.getIntelligentCover(), "AbsCellViewHolder");
                return;
            }
            if (o2("AbsCellViewHolder", video)) {
                this.c = true;
                return;
            }
            if (video.getCover() != null && video.getCover().getUrlList() != null && video.getCover().getUrlList().size() != 0 && !TextUtils.isEmpty(video.getCover().getUrlList().get(0))) {
                l2(video.getCover(), "AbsCellViewHolder");
            } else {
                this.b.setImageResource(R.color.__res_0x7f060040);
            }
        }
    }

    public AbstractC874350YBq(View view) {
        super(view);
        this.h = view.getContext();
    }
}
