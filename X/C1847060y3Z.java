package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.im.zoom.SettingsZoomableFix;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.0y3Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847060y3Z implements InterfaceC398260Fcj {
    public final AbstractC1846960y3P a;
    public C1867260ya9 b;
    public Context c;
    public Context d;

    public C1847060y3Z() {
        this(0);
    }

    public C1847060y3Z(int i) {
        C1846890y3I scene = C1846890y3I.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
    }

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        Context contextLIZJ = this.d;
        if (contextLIZJ == null && (contextLIZJ = this.c) == null) {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        return (int) (contextLIZJ.getResources().getDisplayMetrics().density * i);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0ya9] */
    public final <T> T LIZ(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Object obj = (T) block.invoke();
        boolean z = obj instanceof LayoutInflater;
        Object obj2 = obj;
        if (z) {
            this.c = ((LayoutInflater) obj).getContext();
            final LayoutInflater layoutInflater = (T) ((LayoutInflater) obj);
            this.c = layoutInflater.getContext();
            if (this.a.LIZIZ() && IMViewZoomHelper.LIZJ() && this.b == null) {
                final Context context = layoutInflater.getContext();
                Intrinsics.checkNotNull(context);
                Context contextLJIILIIL = PlatformAbility.LIZIZ.getFont().LJIILIIL(context, this.a);
                if (contextLJIILIIL != null) {
                    this.d = contextLJIILIIL;
                    final AbstractC1846960y3P abstractC1846960y3P = this.a;
                    final LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextLJIILIIL);
                    Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
                    this.b = new LayoutInflater(abstractC1846960y3P, context, layoutInflater, layoutInflaterCloneInContext) { // from class: X.0ya9
                        public final AbstractC1846960y3P LIZ;
                        public final LayoutInflater LIZIZ;
                        public final LayoutInflater LIZJ;

                        @Override // android.view.LayoutInflater
                        public final LayoutInflater cloneInContext(Context context2) {
                            Lazy lazy = SettingsZoomableFix.LIZ;
                            boolean z2 = false;
                            if (!((Boolean) SettingsZoomableFix.LIZ.getValue()).booleanValue() ? !(context2 == null || (context2 instanceof Activity)) : !(context2 == null || (context2 instanceof Activity) || PlatformAbility.LIZIZ.getFont().LJIIIZ(context2) || !C470940ISb.LIZ())) {
                                z2 = true;
                            }
                            LayoutInflater layoutInflater2 = this.LIZIZ;
                            if (z2 && context2 != null) {
                                context2 = ZoomUtils.LJIILL(context2, this.LIZ, true);
                            }
                            LayoutInflater layoutInflaterCloneInContext2 = layoutInflater2.cloneInContext(context2);
                            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext2, "cloneInContext(...)");
                            return layoutInflaterCloneInContext2;
                        }

                        @Override // android.view.LayoutInflater
                        public final View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup) {
                            View viewInflate = this.LIZJ.inflate(xmlPullParser, viewGroup);
                            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                            return viewInflate;
                        }

                        @Override // android.view.LayoutInflater
                        public final View inflate(int i, ViewGroup viewGroup) {
                            View viewInflate = this.LIZJ.inflate(i, viewGroup);
                            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                            return viewInflate;
                        }

                        @Override // android.view.LayoutInflater
                        public final View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z2) {
                            View viewInflate = this.LIZJ.inflate(xmlPullParser, viewGroup, z2);
                            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                            return viewInflate;
                        }

                        @Override // android.view.LayoutInflater
                        public final View inflate(int i, ViewGroup viewGroup, boolean z2) throws Throwable {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZJ, i, viewGroup, z2);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(layoutInflater, context);
                            Intrinsics.checkNotNullParameter(abstractC1846960y3P, "scene");
                            Intrinsics.checkNotNullParameter(context, "originContext");
                            Intrinsics.checkNotNullParameter(layoutInflater, "originInflater");
                            Intrinsics.checkNotNullParameter(layoutInflaterCloneInContext, "delegateInflater");
                            this.LIZ = abstractC1846960y3P;
                            this.LIZIZ = layoutInflater;
                            this.LIZJ = layoutInflaterCloneInContext;
                        }
                    };
                }
            }
            T t2 = (T) this.b;
            obj2 = layoutInflater;
            if (t2 != null) {
                return t2;
            }
        }
        return (T) obj2;
    }
}
