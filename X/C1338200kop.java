package X;

import Y.ACListenerS8S0400000_12;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.flashmob.interest.FlashMobInterestViewHolder;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338200kop extends RecyclerView.Adapter<FlashMobInterestViewHolder> {
    public List<C1338210koq> a;
    public FlashMobDetailCommonData b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1338200kop(List<C1338210koq> itemsData) {
        Intrinsics.checkNotNullParameter(itemsData, "itemsData");
        this.a = itemsData;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0b60, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new FlashMobInterestViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLIZLLL;
        String strLJII;
        String strLJI;
        String strLIZJ;
        String strLJIIIIZZ;
        String strLIZ;
        String authorUid;
        Integer awemeType;
        String relationTag;
        String text;
        Long creatorUid;
        String id;
        String strLIZ2;
        String strLJIIIIZZ2;
        FlashMobInterestViewHolder holder = (FlashMobInterestViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1338210koq c1338210koq = (C1338210koq) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        FlashMobDetailCommonData flashMobDetailCommonData = this.b;
        holder.getClass();
        String strLJFF = null;
        if (c1338210koq != null) {
            strLIZLLL = c1338210koq.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZLLL);
        lightenImageRequestBuilderLoad.into(holder.b);
        lightenImageRequestBuilderLoad.display();
        DuxTextView duxTextView = holder.c;
        if (c1338210koq != null) {
            strLJII = c1338210koq.LJII();
        } else {
            strLJII = null;
        }
        duxTextView.setText(strLJII);
        DuxTextView duxTextView2 = holder.e;
        if (c1338210koq != null) {
            strLJI = c1338210koq.LJI();
        } else {
            strLJI = null;
        }
        duxTextView2.setText(strLJI);
        DuxTextView duxTextView3 = holder.g;
        if (c1338210koq != null) {
            strLIZJ = c1338210koq.LIZJ();
        } else {
            strLIZJ = null;
        }
        duxTextView3.setText(strLIZJ);
        if (c1338210koq != null) {
            strLJIIIIZZ = c1338210koq.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        boolean zIsFromPublishCard = false;
        if (StringExtKt.isNotNullOrEmpty(strLJIIIIZZ)) {
            if (c1338210koq != null) {
                strLJIIIIZZ2 = c1338210koq.LJIIIIZZ();
            } else {
                strLJIIIIZZ2 = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) strLJIIIIZZ2);
            lightenImageRequestBuilderLoad2.into(holder.d);
            lightenImageRequestBuilderLoad2.display();
            holder.d.setVisibility(0);
        }
        if (c1338210koq != null) {
            strLIZ = c1338210koq.LIZ();
        } else {
            strLIZ = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strLIZ)) {
            holder.f.getLayoutParams().width = -2;
            float f = 16;
            holder.f.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            if (c1338210koq != null) {
                strLIZ2 = c1338210koq.LIZ();
            } else {
                strLIZ2 = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load((Object) strLIZ2);
            lightenImageRequestBuilderLoad3.into(holder.h);
            lightenImageRequestBuilderLoad3.display();
            holder.h.setVisibility(0);
        }
        View view = holder.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS8S0400000_12(view, c1338210koq, holder, flashMobDetailCommonData, 0));
        LinearLayout useButton = holder.f;
        Intrinsics.checkNotNullExpressionValue(useButton, "useButton");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(useButton, new ACListenerS8S0400000_12(useButton, c1338210koq, holder, flashMobDetailCommonData, 1));
        FlashMobMobHelper flashMobMobHelper = FlashMobMobHelper.LIZ;
        String videoId = CurPlayVideoRecord.INSTANCE.getVideoId();
        FlashMobDetailCommonData flashMobDetailCommonData2 = this.b;
        if (flashMobDetailCommonData2 != null) {
            authorUid = flashMobDetailCommonData2.getAuthorUid();
        } else {
            authorUid = null;
        }
        FlashMobDetailCommonData flashMobDetailCommonData3 = this.b;
        if (flashMobDetailCommonData3 != null) {
            awemeType = flashMobDetailCommonData3.getAwemeType();
        } else {
            awemeType = null;
        }
        FlashMobDetailCommonData flashMobDetailCommonData4 = this.b;
        if (flashMobDetailCommonData4 != null) {
            relationTag = flashMobDetailCommonData4.getRelationTag();
        } else {
            relationTag = null;
        }
        FlashMobDetailCommonData flashMobDetailCommonData5 = this.b;
        if (flashMobDetailCommonData5 != null) {
            text = flashMobDetailCommonData5.getText();
        } else {
            text = null;
        }
        FlashMobDetailCommonData flashMobDetailCommonData6 = this.b;
        if (flashMobDetailCommonData6 != null) {
            creatorUid = flashMobDetailCommonData6.getCreatorUid();
        } else {
            creatorUid = null;
        }
        FlashMobDetailCommonData flashMobDetailCommonData7 = this.b;
        if (flashMobDetailCommonData7 != null) {
            id = flashMobDetailCommonData7.getId();
        } else {
            id = null;
        }
        FlashMobDetailCommonData flashMobDetailCommonData8 = this.b;
        if (flashMobDetailCommonData8 != null) {
            zIsFromPublishCard = flashMobDetailCommonData8.isFromPublishCard();
        }
        if (c1338210koq != null) {
            strLJFF = c1338210koq.LJFF();
        }
        flashMobMobHelper.getClass();
        FlashMobMobHelper.LIZ("flash_detail_sucai_card_show", videoId, authorUid, "flash_mob_detail", awemeType, relationTag, text, creatorUid, id, zIsFromPublishCard, strLJFF, null);
    }
}
