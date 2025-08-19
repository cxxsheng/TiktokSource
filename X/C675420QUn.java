package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675420QUn extends RecyclerView.Adapter<C675440QUp> {
    public final AvAlbumModel a;
    public final C675430QUo b;
    public final Function1<String, Boolean> c;
    public final Function1<String, String> d;
    public final Function2<String, Integer, Unit> e;
    public final List<String> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.f).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C675440QUp(new DuxTextView(context, null, 0), this.b, this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String tag;
        int i2;
        String str;
        GradientDrawable gradientDrawable;
        int i3;
        C675440QUp holder = (C675440QUp) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.f).size()) {
            Function1<String, String> function1 = this.d;
            if (function1 == 0 || (tag = (String) function1.invoke(((ArrayList) this.f).get(i))) == null) {
                tag = (String) ((ArrayList) this.f).get(i);
            }
            boolean zBooleanValue = ((Boolean) this.c.invoke(((ArrayList) this.f).get(i))).booleanValue();
            holder.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            holder.a.setText(tag);
            DuxTextView duxTextView = holder.a;
            C675430QUo c675430QUo = holder.b;
            if (zBooleanValue) {
                i2 = c675430QUo.LIZLLL;
            } else {
                i2 = c675430QUo.LJ;
            }
            duxTextView.setTextColor(i2);
            DuxTextView duxTextView2 = holder.a;
            Integer num = null;
            if (zBooleanValue) {
                num = 550;
            }
            AnonymousClass0453.LIZ(duxTextView2, num);
            Drawable background = holder.a.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                C675430QUo c675430QUo2 = holder.b;
                if (zBooleanValue) {
                    i3 = c675430QUo2.LIZIZ;
                } else {
                    i3 = c675430QUo2.LIZJ;
                }
                gradientDrawable.setColor(i3);
            }
            AvAlbumModel avAlbumModel = this.a;
            Function1<String, String> function12 = this.d;
            if (function12 == 0 || (str = (String) function12.invoke(((ArrayList) this.f).get(i))) == null) {
                str = (String) ((ArrayList) this.f).get(i);
            }
            AvAlbumMobUtilsKt.LJIIZILJ(avAlbumModel, str, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C675420QUn(AvAlbumModel avAlbumModel, C675430QUo config, Function1<? super String, Boolean> isSelected, Function1<? super String, String> function1, Function2<? super String, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(isSelected, "isSelected");
        this.a = avAlbumModel;
        this.b = config;
        this.c = isSelected;
        this.d = function1;
        this.e = function2;
        this.f = new ArrayList();
    }
}
