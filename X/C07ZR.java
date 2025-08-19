package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.widget.SuggestFlipper;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ZR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07ZR implements C07ZB<C07ZT> {
    public final View LIZ;
    public final Context LIZIZ;
    public final C07ZE<C07ZL> LIZJ;
    public ViewGroup LIZLLL;
    public TextView LJ;
    public SuggestFlipper LJFF;
    public View LJI;
    public final C1924907Zc LJII;
    public final C07ZQ LJIIIIZZ;

    @Override // X.C07ZB
    public final void destroy() {
        C07ZU.LIZJ("SuggestVH destroy!");
        SuggestFlipper suggestFlipper = this.LJFF;
        if (suggestFlipper != null) {
            suggestFlipper.LIZ();
        }
    }

    public final void LIZ() {
        SuggestFlipper suggestFlipper = this.LJFF;
        if (suggestFlipper != null && suggestFlipper.h.size() >= 2 && !suggestFlipper.i) {
            suggestFlipper.i = true;
            suggestFlipper.d.reset();
            suggestFlipper.e.reset();
            MainThreadPostUtils.LIZJ(suggestFlipper.k, 5000L);
        }
    }

    @Override // X.C07ZB
    public final void init() {
        C07ZU.LIZJ("SuggestVH inited!");
        this.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.zin);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ziy);
        SuggestFlipper suggestFlipper = (SuggestFlipper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.zir);
        if (suggestFlipper != null) {
            C07ZQ callBack = this.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            suggestFlipper.j.add(callBack);
        } else {
            suggestFlipper = null;
        }
        this.LJFF = suggestFlipper;
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.zio);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.07ZQ] */
    public C07ZR(View rootView, Context context, C07ZE<C07ZL> actionController) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actionController, "actionController");
        this.LIZ = rootView;
        this.LIZIZ = context;
        this.LIZJ = actionController;
        this.LJII = new C1924907Zc();
        this.LJIIIIZZ = new InterfaceC1926107Zo() { // from class: X.07ZQ
            @Override // X.InterfaceC1926107Zo
            public final void LIZIZ(View view) {
                C07Z9 c07z9LJIIL;
                Object tag = view.getTag(R.id._1d__res_0x7f0ab26c);
                if (tag != null && (c07z9LJIIL = this.LIZ.LIZJ.LJIIL()) != null) {
                    c07z9LJIIL.LIZ(tag.toString(), "show");
                }
            }

            @Override // X.InterfaceC1926107Zo
            public final void LIZ(List<? extends View> views) {
                Intrinsics.checkNotNullParameter(views, "views");
                Iterator<? extends View> it = views.iterator();
                while (it.hasNext()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(it.next(), null);
                }
                C1924907Zc c1924907Zc = this.LIZ.LJII;
                c1924907Zc.getClass();
                for (View view : views) {
                    if (c1924907Zc.LIZ.size() < 5 && view != null) {
                        c1924907Zc.LIZ.add(view);
                    }
                }
            }
        };
    }
}
