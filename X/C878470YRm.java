package X;

import Y.ACListenerS14S0400000_21;
import Y.ACListenerS22S0300000_21;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.mob.helpers.MusicAladdinMobHelper;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdin;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878470YRm extends BaseAdapter<Music> {
    public SearchEnterParam A;
    public final FragmentActivity x;
    public ItemMobParam y;
    public SearchMusicAladdin z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C878480YRn c878480YRn;
        ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C878480YRn) && (c878480YRn = (C878480YRn) holder) != null && (viewOnClickListenerC878510YRq = c878480YRn.b) != null) {
            viewOnClickListenerC878510YRq.e.Yk1(viewOnClickListenerC878510YRq.b, viewOnClickListenerC878510YRq);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        C878480YRn c878480YRn;
        ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C878480YRn) && (c878480YRn = (C878480YRn) holder) != null && (viewOnClickListenerC878510YRq = c878480YRn.b) != null) {
            viewOnClickListenerC878510YRq.e.rl1(viewOnClickListenerC878510YRq);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C878470YRm(List<? extends Music> musics, FragmentActivity mActivity) {
        Intrinsics.checkNotNullParameter(musics, "musics");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.x = mActivity;
        this.mItems = musics;
        setShowFooter(false);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3087, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C878480YRn(this.x, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws JSONException {
        final C878480YRn c878480YRn;
        String string;
        String docId;
        String enterSearchFrom;
        SearchEnterParam searchEnterParam;
        if ((viewHolder instanceof C878480YRn) && (c878480YRn = (C878480YRn) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            final Music music = (Music) obj;
            ItemMobParam itemMobParam = this.y;
            SearchMusicAladdin searchMusicAladdin = this.z;
            SearchEnterParam searchEnterParam2 = this.A;
            Intrinsics.checkNotNullParameter(music, "music");
            c878480YRn.b = new ViewOnClickListenerC878510YRq((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.nbh), c878480YRn.a, (C0YR9) null, new InterfaceC878500YRp() { // from class: X.0YRj
                @Override // X.InterfaceC878500YRp
                public final void K(int i2) {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            MusicAladdinMobHelper musicAladdinMobHelperH2 = c878480YRn.h2();
                            Music music2 = music;
                            View itemView = c878480YRn.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            musicAladdinMobHelperH2.Yk1(music2, C1184410gom.LIZ(itemView), "click_pause_music");
                            return;
                        }
                        return;
                    }
                    MusicAladdinMobHelper musicAladdinMobHelperH22 = c878480YRn.h2();
                    Music music3 = music;
                    View itemView2 = c878480YRn.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    musicAladdinMobHelperH22.Yk1(music3, C1184410gom.LIZ(itemView2), "click_play_music");
                }
            });
            SearchResultParam searchResultParam = (SearchResultParam) c878480YRn.c.getValue();
            String str = "";
            if (searchResultParam != null) {
                searchResultParam.getKeyword();
            }
            ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq = c878480YRn.b;
            if (viewOnClickListenerC878510YRq != null) {
                SearchResultParam searchResultParam2 = (SearchResultParam) c878480YRn.c.getValue();
                if (searchResultParam2 == null || (searchEnterParam = searchResultParam2.getSearchEnterParam()) == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
                    enterSearchFrom = "";
                }
                viewOnClickListenerC878510YRq.g = enterSearchFrom;
            }
            ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq2 = c878480YRn.b;
            if (viewOnClickListenerC878510YRq2 != null) {
                viewOnClickListenerC878510YRq2.i = music;
                viewOnClickListenerC878510YRq2.LIZIZ();
            }
            FrescoHelper.LJIIJJI(music.getCoverThumb(), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.v_w_res_0x7f0a921a));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.gmh)).setText(music.getMusicName());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.gmf)).setText(music.getAuthorName());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.gmo);
            Resources resources = c878480YRn.a.getResources();
            boolean z = true;
            if (resources == null || (string = resources.getString(R.string.__res_0x7f11601a, C0QY6.LIZ(music.getDuration() * 1000), C865630Xqo.LIZ(music.getUserCount()))) == null) {
                string = "";
            }
            textView.setText(string);
            String musicName = music.getMusicName();
            if (musicName != null && musicName.length() != 0) {
                z = false;
            }
            if (!z && music.isOriginMusic()) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.m_5_res_0x7f0a597e)).setVisibility(0);
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.m_5_res_0x7f0a597e)).setVisibility(8);
            }
            FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.nev), new JSONObject(music.getExtra()).optString("top_tag_url"));
            if (i < 3) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.nev)).setVisibility(0);
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.nev)).setVisibility(8);
            }
            JSONObject jSONObject = new JSONObject();
            if (itemMobParam != null) {
                jSONObject.put("search_id", itemMobParam.LJIIL);
                if (searchMusicAladdin != null && (docId = searchMusicAladdin.getDocId()) != null) {
                    str = docId;
                }
                jSONObject.put("search_result_id", str);
                jSONObject.put("search_keyword", itemMobParam.LJFF);
                jSONObject.put("list_item_id", music.getMid());
                jSONObject.put("search_enter_from", itemMobParam.LJII);
                jSONObject.put("token_type", "music_top_list");
            }
            String strLIZIZ = FunctoolsKt.LIZIZ(c878480YRn);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildSearchParams: ");
            sb.append(jSONObject);
            C1181120gjT.LIZ(strLIZIZ, StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c878480YRn.itemView, R.id.cdc), new ACListenerS14S0400000_21(c878480YRn, music, jSONObject, searchEnterParam2, 2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c878480YRn.itemView, new ACListenerS22S0300000_21(music, c878480YRn, jSONObject, 8));
        }
    }
}
