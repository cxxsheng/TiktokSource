package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0teg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1677870teg extends RecyclerView.ViewHolder {
    public static final Field i;
    public final View a;
    public Fragment b;
    public FamiliarFeed c;
    public Aweme d;
    public final int[] e;
    public final Rect f;
    public InterfaceC972203kL g;
    public final C1677860tef h;

    public void LIZLLL() {
    }

    public abstract View createView(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup);

    public View h2() {
        return null;
    }

    public void j2() {
    }

    public void onViewAttachedToWindow() {
    }

    public void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void onViewDetachedFromWindow() {
    }

    public void onViewRecycled() {
    }

    public void stopPlay() {
    }

    static {
        Field declaredField = RecyclerView.ViewHolder.class.getDeclaredField("itemView");
        declaredField.setAccessible(true);
        i = declaredField;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tef] */
    public AbstractC1677870teg(View view) {
        super(view);
        this.a = view;
        this.e = new int[2];
        this.f = new Rect();
        this.h = new AbstractC1678190tfC() { // from class: X.0tef
            @Override // X.AbstractC1678190tfC
            public final Aweme LIZ() {
                return this.LIZIZ.d;
            }

            @Override // X.AbstractC1678190tfC
            public final int LIZJ() {
                return this.LIZIZ.getAdapterPosition();
            }

            @Override // X.AbstractC1678190tfC
            public final void LJFF() {
                this.LIZIZ.stopPlay();
            }

            @Override // X.AbstractC1678190tfC
            public final Rect LIZIZ() {
                AbstractC1677870teg abstractC1677870teg = this.LIZIZ;
                View viewH2 = abstractC1677870teg.h2();
                if (viewH2 == null) {
                    return new Rect();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewH2, abstractC1677870teg.e);
                Rect rect = abstractC1677870teg.f;
                int[] iArr = abstractC1677870teg.e;
                int i2 = iArr[0];
                rect.set(i2, iArr[1], viewH2.getWidth() + i2, abstractC1677870teg.e[1] + viewH2.getHeight());
                return abstractC1677870teg.f;
            }

            @Override // X.AbstractC1678190tfC
            public final void LJ() {
                String aid;
                InterfaceC986203mb interfaceC986203mbLIZIZ;
                Aweme aweme;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StoryBaseViewHolder onFocusContent focusItem = ");
                FamiliarFeed familiarFeed = this.LIZIZ.c;
                if (familiarFeed != null && (aweme = familiarFeed.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                StringBuilderCache.release(sb);
                InterfaceC972203kL interfaceC972203kL = this.LIZIZ.g;
                if (interfaceC972203kL != null && (interfaceC986203mbLIZIZ = interfaceC972203kL.LIZIZ()) != null) {
                    interfaceC986203mbLIZIZ.Nr0(this.LIZIZ.c);
                }
                this.LIZIZ.LIZLLL();
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC1677870teg(InterfaceC972203kL interfaceC972203kL) {
        Context context;
        Fragment fragment;
        if (interfaceC972203kL != null && (fragment = interfaceC972203kL.getFragment()) != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        this(new View(context));
    }

    public void i2(int i2, FamiliarFeed data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c = data;
        this.d = data.getAweme();
    }
}
