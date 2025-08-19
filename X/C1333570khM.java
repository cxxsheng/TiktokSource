package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.ss.android.ugc.aweme.choosemusic.adapter.BulletMusicPlayHelper;
import com.ss.android.ugc.aweme.choosemusic.bullet.MusicBulletDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0khM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333570khM extends RecyclerView.ViewHolder implements InterfaceC1333590khO {
    public static final /* synthetic */ int h = 0;
    public final RecyclerView a;
    public MusicBulletDelegate b;
    public C1333470khC c;
    public C1333560khL d;
    public String e;
    public final Lazy f;
    public boolean g;

    @Override // X.InterfaceC1333590khO
    public final void onViewRecycled() throws JSONException {
        MusicBulletDelegate musicBulletDelegate = this.b;
        if (musicBulletDelegate != null) {
            IBulletContainer iBulletContainer = musicBulletDelegate.g;
            if (iBulletContainer != null) {
                iBulletContainer.onEnterBackground();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "recycled");
            musicBulletDelegate.LJJJI("pageScroll", jSONObject);
            musicBulletDelegate.i = true;
        }
    }

    public final void h2() {
        String second;
        int i;
        JSONObject jSONObject;
        int iLJFF;
        Pair<C409960Fvb, String> value;
        C409960Fvb first;
        Pair<C409960Fvb, String> value2;
        MusicBulletDelegate musicBulletDelegate = this.b;
        if (musicBulletDelegate != null) {
            musicBulletDelegate.r = this.e;
            musicBulletDelegate.p = this.c;
            musicBulletDelegate.q = this.d;
            JSONObject jSONObject2 = new JSONObject();
            BulletMusicPlayHelper bulletMusicPlayHelper = (BulletMusicPlayHelper) this.f.getValue();
            if (bulletMusicPlayHelper == null || (value2 = bulletMusicPlayHelper.a.getValue()) == null || (second = value2.getSecond()) == null) {
                second = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            jSONObject2.put("playing_music_id", second);
            BulletMusicPlayHelper bulletMusicPlayHelper2 = (BulletMusicPlayHelper) this.f.getValue();
            if (bulletMusicPlayHelper2 != null && (value = bulletMusicPlayHelper2.a.getValue()) != null && (first = value.getFirst()) != null) {
                i = first.LIZ;
            } else {
                i = -1;
            }
            jSONObject2.put("playing_music_status", i);
            if (this.f.getValue() != null) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject2.put("latest_playing_music_extra", jSONObject);
            BulletMusicPlayHelper bulletMusicPlayHelper3 = (BulletMusicPlayHelper) this.f.getValue();
            if (bulletMusicPlayHelper3 != null) {
                iLJFF = bulletMusicPlayHelper3.c.LJFF();
            } else {
                iLJFF = 0;
            }
            jSONObject2.put("current_time", iLJFF / 1000);
            jSONObject2.put("showClipIcon", this.g ? 1 : 0);
            musicBulletDelegate.s = jSONObject2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1333570khM(C0LYF itemView, RecyclerView recyclerView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = recyclerView;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 81));
        this.g = true;
    }
}
