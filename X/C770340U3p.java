package X;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770340U3p extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Integer a;
    public final /* synthetic */ ImagePublishBigCoverContainer b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b.j).size();
    }

    public C770340U3p(ImagePublishBigCoverContainer imagePublishBigCoverContainer) {
        this.b = imagePublishBigCoverContainer;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0334, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C770410U3w(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        boolean z;
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof C770410U3w)) {
            return;
        }
        final ImagePublishBigCoverContainer imagePublishBigCoverContainer = this.b;
        final C770410U3w c770410U3w = (C770410U3w) holder;
        View view = c770410U3w.b;
        if (i == imagePublishBigCoverContainer.getCurrentItem() && imagePublishBigCoverContainer.f12620m.getValue(imagePublishBigCoverContainer, ImagePublishBigCoverContainer.G[2]).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
        int i3 = C1377205Kl.LIZ[((C752010TVc) ((ArrayList) imagePublishBigCoverContainer.j).get(i)).LIZIZ.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                c770410U3w.c.setVisibility(8);
            } else {
                c770410U3w.c.setVisibility(0);
                View view2 = c770410U3w.c;
                view2.setBackgroundDrawable(AppCompatResources.getDrawable(view2.getContext(), R.drawable.__res_0x7f082a20));
            }
        } else {
            c770410U3w.c.setVisibility(0);
            View view3 = c770410U3w.c;
            view3.setBackgroundDrawable(AppCompatResources.getDrawable(view3.getContext(), R.drawable.__res_0x7f082a21));
        }
        String str = ((C752010TVc) ((ArrayList) imagePublishBigCoverContainer.j).get(i)).LIZ;
        if (!Intrinsics.areEqual(str, c770410U3w.a.getTag())) {
            c770410U3w.a.setTag(str);
            imagePublishBigCoverContainer.H1(c770410U3w.a);
            c770410U3w.a.setImageURI(Uri.fromFile(new File(str)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c770410U3w.a, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0U3s
            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ImagePublishBigCoverContainer imagePublishBigCoverContainer2 = imagePublishBigCoverContainer;
                if (!imagePublishBigCoverContainer2.k.getValue(imagePublishBigCoverContainer2, ImagePublishBigCoverContainer.G[0]).booleanValue()) {
                    ViewPager2 viewPager2 = imagePublishBigCoverContainer.i;
                    if (viewPager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
                        viewPager2 = null;
                    }
                    viewPager2.setCurrentItem(c770410U3w.getLayoutPosition(), false);
                    Function2<Integer, Boolean, Unit> onItemClickListener = imagePublishBigCoverContainer.getOnItemClickListener();
                    if (onItemClickListener != null) {
                        onItemClickListener.invoke(Integer.valueOf(c770410U3w.getLayoutPosition()), Boolean.TRUE);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(600, 2);
            }
        });
        InterfaceC766370Tv6 onViewHolderEventListener = this.b.getOnViewHolderEventListener();
        if (onViewHolderEventListener != null) {
            onViewHolderEventListener.LIZ(holder, i);
        }
    }
}
