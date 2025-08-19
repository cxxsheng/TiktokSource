package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301150BkU extends RecyclerView.Adapter<C286360B4d> {
    public final ArrayList<Object> a = new ArrayList<>();
    public ArrayList<Object> b;
    public ICollectClickListener c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.a.get(i) instanceof SongListInfo) {
            return 0;
        }
        if (this.a.get(i) instanceof C301200BkZ) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        C286360B4d c301160BkV;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                c301160BkV = new C286360B4d(parent) { // from class: X.0BHN
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(R.layout.__res_0x7f0d23dc, parent);
                        Intrinsics.checkNotNullParameter(parent, "viewGroup");
                    }
                };
            } else {
                c301160BkV = new C301170BkW(parent);
            }
        } else {
            c301160BkV = new C301160BkV(parent);
        }
        c301160BkV.b = this.c;
        return c301160BkV;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SongListInfo songListInfo;
        String str;
        C286360B4d holder = (C286360B4d) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C301160BkV) {
            C301160BkV c301160BkV = (C301160BkV) holder;
            Object obj = this.a.get(i);
            GenericDraweeHierarchy hierarchy = null;
            if (obj instanceof SongListInfo) {
                songListInfo = (SongListInfo) obj;
            } else {
                songListInfo = null;
            }
            ICollectClickListener iCollectClickListener = this.c;
            c301160BkV.getClass();
            if (songListInfo != null) {
                List<String> urlList = songListInfo.getPicUrl().getUrlList();
                if (urlList != null) {
                    str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    SmartImageView smartImageView = c301160BkV.d;
                    if (smartImageView != null) {
                        smartImageView.setImageURI(str);
                    }
                } else {
                    SmartImageView smartImageView2 = c301160BkV.d;
                    if (smartImageView2 != null) {
                        smartImageView2.setActualImageResource(R.drawable.__res_0x7f084514);
                    }
                }
                SmartImageView smartImageView3 = c301160BkV.d;
                if (smartImageView3 != null) {
                    hierarchy = smartImageView3.getHierarchy();
                }
                ICollectClickListener iCollectClickListener2 = c301160BkV.b;
                if (iCollectClickListener2 != null && iCollectClickListener2.useMiniLuna()) {
                    if (songListInfo.getCategory() == 1) {
                        if (hierarchy != null) {
                            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084550);
                            hierarchy.setFailureImage(R.drawable.__res_0x7f084550);
                        }
                    } else if (songListInfo.getCategory() == 7) {
                        if (hierarchy != null) {
                            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f08454f);
                            hierarchy.setFailureImage(R.drawable.__res_0x7f08454f);
                        }
                    } else if (hierarchy != null) {
                        hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084508);
                        hierarchy.setFailureImage(R.drawable.__res_0x7f084508);
                    }
                } else if (hierarchy != null) {
                    hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084514);
                    hierarchy.setFailureImage(R.drawable.__res_0x7f084514);
                }
                if (songListInfo.getPrivacyStatus() == 0 && C2189441Afj.LIZIZ(songListInfo)) {
                    c301160BkV.g.setVisibility(0);
                } else {
                    c301160BkV.g.setVisibility(8);
                }
                TextView textView = c301160BkV.f;
                if (textView != null) {
                    textView.setText(songListInfo.getTitle());
                }
                if (songListInfo.isInvalid()) {
                    c301160BkV.d.setAlpha(0.5f);
                    c301160BkV.f.setAlpha(0.2f);
                } else {
                    c301160BkV.d.setAlpha(1.0f);
                    c301160BkV.f.setAlpha(1.0f);
                }
                if (C2189441Afj.LIZIZ(songListInfo) && songListInfo.getCategory() == 1 && iCollectClickListener != null && iCollectClickListener.w8()) {
                    c301160BkV.e.setImageResource(R.drawable.__res_0x7f08457f);
                } else {
                    c301160BkV.e.setImageResource(R.drawable.__res_0x7f08453a);
                }
                c301160BkV.e.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c301160BkV.itemView, new ACListenerS19S0200000_6(songListInfo, c301160BkV, 84));
                return;
            }
            return;
        }
        if (holder instanceof C301170BkW) {
            C301170BkW c301170BkW = (C301170BkW) holder;
            ImageView imageView = c301170BkW.c;
            if (imageView == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(c301170BkW, 443));
            return;
        }
        if (!(holder instanceof C0BHN)) {
            return;
        }
        C0BHN c0bhn = (C0BHN) holder;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0bhn.itemView, new ACListenerS43S0100000_6(c0bhn, 442));
    }
}
