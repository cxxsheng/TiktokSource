package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ScrollPageTextConfig;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0h6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1195450h6a extends BaseModule implements C0ZFC {
    public C1217090hfU d;
    public TextView e;
    public View j;
    public RecyclerView k;
    public AppBarLayout l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC1190590gyk f3041m;
    public int n;
    public int o;
    public int p;
    public ImageView s;
    public final String f = ScrollPageTextConfig.LIZ().getUpConfig().getDefaultText();
    public final String g = ScrollPageTextConfig.LIZ().getUpConfig().getTargetText();
    public final String h = ScrollPageTextConfig.LIZ().getDownConfig().getDefaultText();
    public final String i = ScrollPageTextConfig.LIZ().getDownConfig().getTargetText();
    public final float q = C938603ev.LIZ(80);
    public String r = "";

    /* renamed from: t, reason: collision with root package name */
    public String f3042t = "";

    @Override // X.C0ZFC
    public final ViewGroup getView() {
        return this.d;
    }

    public final void J0(String str) {
        if (!Intrinsics.areEqual(str, this.r)) {
            this.r = str;
            TextView textView = this.e;
            if (textView != null) {
                textView.setText(str);
            }
        }
    }

    public final void I0(String str) {
        Context context;
        if (Intrinsics.areEqual(str, this.f3042t)) {
            return;
        }
        this.f3042t = str;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(str)));
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            context = c0zhlB0.LIZ;
        } else {
            context = null;
        }
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.loadBitmap(new C1190740gyz() { // from class: X.0gyy
            @Override // X.C1190740gyz, com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                ImageView imageView;
                if (bitmap != null && (imageView = this.a.s) != null) {
                    imageView.setImageBitmap(bitmap);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        AppBarLayout appBarLayoutLJIILL;
        Object next;
        View viewLJJIJL;
        RecyclerView recyclerView;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            appBarLayoutLJIILL = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL = interfaceC891850Ys0.LJJIJL();
        } else {
            viewLJJIJL = null;
        }
        if (viewLJJIJL instanceof RecyclerView) {
            recyclerView = (RecyclerView) viewLJJIJL;
        } else {
            recyclerView = null;
        }
        this.k = recyclerView;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC899590ZAs) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC899590ZAs)) {
            next2 = null;
        }
        InterfaceC899590ZAs interfaceC899590ZAs = (InterfaceC899590ZAs) next2;
        if (interfaceC899590ZAs != null) {
            appBarLayoutLJIILL = interfaceC899590ZAs.LJIILL();
        }
        this.l = appBarLayoutLJIILL;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void u(C0ZHL moduleContext) {
        String darkIconUrl;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        final SearchData searchDataLJII = C897930Z4i.LJII(moduleContext);
        if (searchDataLJII == null) {
            return;
        }
        Context context = moduleContext.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ebc, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kmc);
        this.e = textView;
        if (textView != null) {
            textView.setText(this.f);
        }
        this.s = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.klu);
        if (!C0Z8X.LIZ(context)) {
            darkIconUrl = ScrollPageTextConfig.LIZ().getUpConfig().getIconUrl();
        } else {
            darkIconUrl = ScrollPageTextConfig.LIZ().getUpConfig().getDarkIconUrl();
        }
        if (darkIconUrl != null) {
            I0(darkIconUrl);
        }
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1217090hfU c1217090hfU = new C1217090hfU(context);
        this.d = c1217090hfU;
        c1217090hfU.setHeaderView(this.j);
        C1217090hfU c1217090hfU2 = this.d;
        if (c1217090hfU2 != null) {
            c1217090hfU2.setTargetDragDistance(this.q);
        }
        C1217090hfU c1217090hfU3 = this.d;
        if (c1217090hfU3 != null) {
            c1217090hfU3.setListener(new InterfaceC1195480h6d() { // from class: X.0h6b
                @Override // X.InterfaceC1195480h6d
                public final void LIZIZ(int i) {
                    final int position;
                    if (i <= 0) {
                        position = searchDataLJII.getPosition() - 1;
                    } else {
                        position = searchDataLJII.getPosition() + 1;
                    }
                    final C1195450h6a c1195450h6a = this;
                    C1217090hfU c1217090hfU4 = c1195450h6a.d;
                    if (c1217090hfU4 != null) {
                        TimonTransmit.android_view_View_postDelayed(c1217090hfU4, new Runnable() { // from class: X.0gyx
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                KeyEventDispatcher.Component component;
                                InterfaceC1190710gyw interfaceC1190710gyw;
                                InterfaceC1178870gfq interfaceC1178870gfq;
                                C0ZHL c0zhlB0 = c1195450h6a.B0();
                                InterfaceC1190660gyr interfaceC1190660gyrDf = null;
                                if (c0zhlB0 != null) {
                                    component = c0zhlB0.LIZJ;
                                } else {
                                    component = null;
                                }
                                if ((component instanceof InterfaceC1178870gfq) && (interfaceC1178870gfq = (InterfaceC1178870gfq) component) != null) {
                                    interfaceC1190660gyrDf = interfaceC1178870gfq.df(AbilityId.VISUAL_VIEW_CONTROLLER.getId());
                                }
                                if ((interfaceC1190660gyrDf instanceof InterfaceC1190710gyw) && (interfaceC1190710gyw = (InterfaceC1190710gyw) interfaceC1190660gyrDf) != null) {
                                    interfaceC1190710gyw.LJII(position, true);
                                }
                            }
                        }, 300L);
                    }
                }

                @Override // X.InterfaceC1195480h6d
                public final void LIZ(float f, int i) {
                    Context context2;
                    C1195450h6a c1195450h6a = this;
                    if (i > 0) {
                        ImageView imageView = c1195450h6a.s;
                        if (imageView != null) {
                            imageView.setRotation(180.0f);
                        }
                    } else {
                        ImageView imageView2 = c1195450h6a.s;
                        if (imageView2 != null) {
                            imageView2.setRotation(0.0f);
                        }
                    }
                    C0ZHL c0zhlB0 = c1195450h6a.B0();
                    if (c0zhlB0 != null) {
                        context2 = c0zhlB0.LIZ;
                    } else {
                        context2 = null;
                    }
                    boolean zLIZ = C0Z8X.LIZ(context2);
                    if (i <= 0) {
                        if (zLIZ) {
                            String darkIconUrl2 = ScrollPageTextConfig.LIZ().getUpConfig().getDarkIconUrl();
                            if (darkIconUrl2 != null) {
                                c1195450h6a.I0(darkIconUrl2);
                            }
                        } else {
                            String iconUrl = ScrollPageTextConfig.LIZ().getUpConfig().getIconUrl();
                            if (iconUrl != null) {
                                c1195450h6a.I0(iconUrl);
                            }
                        }
                        C1195450h6a c1195450h6a2 = this;
                        int i2 = c1195450h6a2.n;
                        if (i2 != c1195450h6a2.p) {
                            c1195450h6a2.p = i2;
                            C1217090hfU c1217090hfU4 = c1195450h6a2.d;
                            if (c1217090hfU4 != null) {
                                c1217090hfU4.setBackgroundColor(i2);
                            }
                        }
                        C1195450h6a c1195450h6a3 = this;
                        if (f >= c1195450h6a3.q) {
                            c1195450h6a3.J0(c1195450h6a3.g);
                            return;
                        } else {
                            c1195450h6a3.J0(c1195450h6a3.f);
                            return;
                        }
                    }
                    if (zLIZ) {
                        String darkIconUrl3 = ScrollPageTextConfig.LIZ().getDownConfig().getDarkIconUrl();
                        if (darkIconUrl3 != null) {
                            c1195450h6a.I0(darkIconUrl3);
                        }
                    } else {
                        String iconUrl2 = ScrollPageTextConfig.LIZ().getDownConfig().getIconUrl();
                        if (iconUrl2 != null) {
                            c1195450h6a.I0(iconUrl2);
                        }
                    }
                    C1195450h6a c1195450h6a4 = this;
                    int i3 = c1195450h6a4.o;
                    if (i3 != c1195450h6a4.p) {
                        c1195450h6a4.p = i3;
                        C1217090hfU c1217090hfU5 = c1195450h6a4.d;
                        if (c1217090hfU5 != null) {
                            c1217090hfU5.setBackgroundColor(i3);
                        }
                    }
                    C1195450h6a c1195450h6a5 = this;
                    if (f >= c1195450h6a5.q) {
                        c1195450h6a5.J0(c1195450h6a5.i);
                    } else {
                        c1195450h6a5.J0(c1195450h6a5.h);
                    }
                }
            });
        }
        C1217090hfU c1217090hfU4 = this.d;
        if (c1217090hfU4 != null) {
            c1217090hfU4.setOnChildScrollUpCallback(new InterfaceC1195470h6c() { // from class: X.0h6Z
                @Override // X.InterfaceC1195470h6c
                public final boolean LIZ(int i) {
                    int size;
                    boolean zCanScrollVertically;
                    int top;
                    List<SearchData> list;
                    if (searchDataLJII.getPosition() <= 0 && i < 0) {
                        return true;
                    }
                    int position = searchDataLJII.getPosition() + 1;
                    AbstractC1190590gyk abstractC1190590gyk = this.f3041m;
                    if (abstractC1190590gyk != null && (list = abstractC1190590gyk.a) != null) {
                        size = ((ArrayList) list).size();
                    } else {
                        size = 0;
                    }
                    if (position >= size && i > 0) {
                        return true;
                    }
                    RecyclerView recyclerView = this.k;
                    if (recyclerView != null) {
                        zCanScrollVertically = recyclerView.canScrollVertically(i);
                    } else {
                        zCanScrollVertically = false;
                    }
                    if (i < 0) {
                        if (zCanScrollVertically) {
                            return true;
                        }
                        AppBarLayout appBarLayout = this.l;
                        if (appBarLayout != null) {
                            top = appBarLayout.getTop();
                        } else {
                            top = 0;
                        }
                        C1217090hfU c1217090hfU5 = this.d;
                        Intrinsics.checkNotNull(c1217090hfU5);
                        if (top < c1217090hfU5.getTop()) {
                            return true;
                        }
                        return false;
                    }
                    return zCanScrollVertically;
                }
            });
        }
    }
}
