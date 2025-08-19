package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.topic.ui.viewholder.TopicBulletViewHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Yp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890010Yp2 extends SearchBulletDelegate {
    public Challenge b2;
    public String g2;

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final int LJJIJ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final JSONObject LJJI() throws JSONException {
        String cid;
        JSONObject jSONObjectLJJI = super.LJJI();
        Challenge challenge = this.b2;
        if (challenge != null) {
            cid = challenge.getCid();
        } else {
            cid = null;
        }
        jSONObjectLJJI.put("challenge_id", cid);
        jSONObjectLJJI.put("challenge_session_id", this.g2);
        return jSONObjectLJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C890010Yp2(RecyclerView recyclerView, C885570Yhs c885570Yhs, BulletWrapperView itemView, TopicBulletViewHolder topicBulletViewHolder) {
        super(recyclerView, c885570Yhs, itemView, topicBulletViewHolder);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g2 = "";
    }
}
