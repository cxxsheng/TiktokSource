package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.feed.experiment.ProfileCollectSureExp;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS137S0101000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS86S0201000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19262210Hh extends AbstractC19259810Gj<FavoritesFolderInfo, C19262310Hi> {
    public static final int l = DimensUtilKt.getDp(18);
    public final Context f;
    public final Function2<FavoritesFolderInfo, Integer, Unit> g;
    public final Function1<Integer, Unit> h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    @Override // X.AbstractC19259810Gj, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2ba6, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C19262310Hi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.AbstractC19259810Gj, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Drawable drawableMutate;
        C19262310Hi holder = (C19262310Hi) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.d;
        if (view != null) {
            view.setBackground(C12ZW.LIZJ(this.f, R.drawable.__res_0x7f0857c8));
        }
        AppCompatImageView appCompatImageView = holder.f;
        if (appCompatImageView != null) {
            int iLIZIZ = C12ZW.LIZIZ(R.color.__res_0x7f0600f3, this.f);
            Drawable drawable = ContextCompat.getDrawable(this.f, R.drawable.__res_0x7f082d7b);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, iLIZIZ);
            } else {
                drawableMutate = null;
            }
            appCompatImageView.setImageDrawable(drawableMutate);
        }
        if (i == 0) {
            holder.a.setCompoundDrawables(null, null, null, null);
            SmartImageView smartImageView = holder.c;
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            DmtTextView dmtTextView = holder.g;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            AppCompatImageView appCompatImageView2 = holder.f;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(8);
            }
            holder.b.setCircleOptions((CircleOptions) this.k.getValue());
            SmartImageView smartImageView2 = holder.b;
            int i2 = l;
            smartImageView2.setPadding(i2, i2, i2, i2);
            holder.b.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f084f7a));
            C10RI c10ri = C10RI.LIZ;
            SmartImageView smartImageView3 = holder.b;
            Intrinsics.checkNotNullExpressionValue(smartImageView3, "<get-ivCover>(...)");
            C10RI.LJIJI(c10ri, smartImageView3, R.drawable.__res_0x7f082e49);
            C1258404pP.LIZJ(holder.itemView, new ALambdaS137S0101000_38(this, i, 1));
            if (!ProfileCollectSureExp.LJFF && getItemCount() <= 1) {
                if (getItemCount() == 1) {
                    DuxTextView duxTextView = holder.a;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(8);
                    }
                    DuxTextView duxTextView2 = holder.e;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(0);
                    }
                }
            } else {
                holder.a.setText("新建");
                DuxTextView duxTextView3 = holder.a;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(0);
                }
                DuxTextView duxTextView4 = holder.e;
                if (duxTextView4 != null) {
                    duxTextView4.setVisibility(8);
                }
            }
        } else if (holder instanceof C19262310Hi) {
            DuxTextView duxTextView5 = holder.e;
            if (duxTextView5 != null) {
                duxTextView5.setVisibility(8);
            }
            DuxTextView duxTextView6 = holder.a;
            if (duxTextView6 != null) {
                duxTextView6.setVisibility(0);
            }
            ALambdaS86S0201000_38 aLambdaS86S0201000_38 = new ALambdaS86S0201000_38(holder, this, i, 1);
            int i3 = i - 1;
            if (i3 >= 0 && i3 < this.a.size()) {
                aLambdaS86S0201000_38.invoke(this.a.get(i3));
            }
        }
        super.onBindViewHolder(holder, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19262210Hh(Context context, List list, Function1 createFavouriteFolderListener, Function2 addFavouriteListener) {
        super(list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(addFavouriteListener, "addFavouriteListener");
        Intrinsics.checkNotNullParameter(createFavouriteFolderListener, "createFavouriteFolderListener");
        this.f = context;
        this.g = addFavouriteListener;
        this.h = createFavouriteFolderListener;
        this.i = FavoritesExternalKt.LIZLLL(AFLambdaS298S0000000_2.get$arr$(114));
        this.j = FavoritesExternalKt.LIZLLL(new ALambdaS869S0100000_38(this, 189));
        this.k = FavoritesExternalKt.LIZLLL(AFLambdaS336S0000000_38.get$arr$(238));
    }
}
