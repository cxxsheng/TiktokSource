package X;

import Y.ACListenerS1S0400000_2;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054E, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C054E extends RecyclerView.Adapter<C054F> {
    public final List<PoiTag> a;
    public int b;
    public final RecyclerView c;
    public final Function2<Integer, PoiTag, Boolean> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d19, parent, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        C054F c054f = new C054F(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS1S0400000_2(view, this, view, c054f, 7));
        return c054f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String displayText;
        C054F holder = (C054F) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        PoiTag poiTag = this.a.get(i);
        int i2 = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(poiTag, "poiTag");
        if (poiTag.getCount() >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(poiTag.getDisplayText());
            sb.append('(');
            sb.append(poiTag.getCount());
            sb.append(')');
            displayText = StringBuilderCache.release(sb);
        } else {
            displayText = poiTag.getDisplayText();
        }
        holder.a.setText(displayText);
        DuxTextView duxTextView = holder.a;
        String string = "";
        if (i == i2) {
            Context context = holder.itemView.getContext();
            Object[] objArr = new Object[1];
            String displayText2 = poiTag.getDisplayText();
            if (displayText2 != null) {
                string = displayText2;
            }
            objArr[0] = string;
            string = context.getString(R.string.__res_0x7f116b02, objArr);
        } else {
            String displayText3 = poiTag.getDisplayText();
            if (displayText3 != null) {
                string = displayText3;
            }
        }
        duxTextView.setContentDescription(string);
        if (i == i2) {
            holder.a.setTextColor(holder.c);
            TextPaint paint = holder.a.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "textView.paint");
            paint.setFakeBoldText(true);
            if (!TextUtils.isEmpty(poiTag.getSelectedImage())) {
                String selectedImage = poiTag.getSelectedImage();
                Intrinsics.checkNotNull(selectedImage);
                holder.h2(selectedImage);
                return;
            }
            holder.b.setVisibility(8);
            return;
        }
        holder.a.setTextColor(holder.d);
        TextPaint paint2 = holder.a.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint2, "textView.paint");
        paint2.setFakeBoldText(false);
        if (!TextUtils.isEmpty(poiTag.getUnSelectedImage())) {
            String unSelectedImage = poiTag.getUnSelectedImage();
            Intrinsics.checkNotNull(unSelectedImage);
            holder.h2(unSelectedImage);
            return;
        }
        holder.b.setVisibility(8);
    }

    public C054E(int i, RecyclerView recyclerView, List poiTagDataList, Function2 selectAction) {
        Intrinsics.checkNotNullParameter(poiTagDataList, "poiTagDataList");
        Intrinsics.checkNotNullParameter(selectAction, "selectAction");
        this.a = poiTagDataList;
        this.b = i;
        this.c = recyclerView;
        this.d = selectAction;
    }
}
