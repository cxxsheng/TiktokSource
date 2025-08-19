package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonPlugin;
import io.noties.markwon.Prop;
import io.noties.markwon.RenderProps;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableLoader;
import io.noties.markwon.image.ImageSize;
import io.noties.markwon.image.ImageSizeResolver;
import io.noties.markwon.inject.IInjectParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Esz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299581Esz {
    public final Context LIZ;
    public IInjectParser LIZLLL;
    public final List<MarkwonPlugin> LIZIZ = new ArrayList(3);
    public final TextView.BufferType LIZJ = TextView.BufferType.SPANNABLE;
    public boolean LJ = true;

    /* JADX WARN: Type inference failed for: r0v29, types: [X.1GA7] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.1EtK] */
    public final C2299801EtL LIZ() {
        if (!((ArrayList) this.LIZIZ).isEmpty()) {
            List<MarkwonPlugin> list = this.LIZIZ;
            C2221791Bqo c2221791Bqo = new C2221791Bqo(list);
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                c2221791Bqo.LIZ((MarkwonPlugin) it.next());
            }
            List<MarkwonPlugin> list2 = c2221791Bqo.LIZIZ;
            C2300031Eti c2300031Eti = new C2300031Eti();
            C2299491Esq c2299491Esq = new C2299491Esq(this.LIZ.getResources().getDisplayMetrics().density);
            C2299521Est c2299521Est = new C2299521Est();
            c2299521Est.LJIILLIIL = c2299491Esq.LIZ(8);
            c2299521Est.LIZJ = c2299491Esq.LIZ(24);
            c2299521Est.LIZLLL = c2299491Esq.LIZ(4);
            c2299521Est.LJIIJ = c2299491Esq.LIZ(1);
            c2299521Est.LJIJI = c2299491Esq.LIZ(1);
            c2299521Est.LJJI = c2299491Esq.LIZ(4);
            MarkwonConfiguration.Builder builder = new MarkwonConfiguration.Builder();
            final C2299781EtJ c2299781EtJ = new C2299781EtJ();
            C2299761EtH c2299761EtH = new C2299761EtH();
            ArrayList arrayList = (ArrayList) list2;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                MarkwonPlugin markwonPlugin = (MarkwonPlugin) it2.next();
                markwonPlugin.configureParser(c2300031Eti);
                markwonPlugin.configureTheme(c2299521Est);
                markwonPlugin.configureConfiguration(builder);
                markwonPlugin.configureVisitor(c2299781EtJ);
                markwonPlugin.configureSpansFactory(c2299761EtH);
            }
            MarkwonTheme markwonTheme = new MarkwonTheme(c2299521Est);
            C2299831EtO c2299831EtO = new C2299831EtO(Collections.unmodifiableMap(c2299761EtH.LIZ));
            builder.LIZ = markwonTheme;
            builder.LJFF = c2299831EtO;
            if (builder.LIZIZ == null) {
                builder.LIZIZ = new AsyncDrawableLoader() { // from class: X.0zPx
                    @Override // io.noties.markwon.image.AsyncDrawableLoader
                    public final void cancel(AsyncDrawable asyncDrawable) {
                    }

                    @Override // io.noties.markwon.image.AsyncDrawableLoader
                    public final void load(AsyncDrawable asyncDrawable) {
                    }

                    @Override // io.noties.markwon.image.AsyncDrawableLoader
                    public final Drawable placeholder(AsyncDrawable asyncDrawable) {
                        return null;
                    }
                };
            }
            if (builder.LIZJ == null) {
                builder.LIZJ = new InterfaceC2299411Esi() { // from class: X.1EvM
                    @Override // X.InterfaceC2299411Esi
                    public final CharSequence LIZ(String str, String str2) {
                        return str2;
                    }
                };
            }
            if (builder.LIZLLL == null) {
                builder.LIZLLL = new InterfaceC2298131Eqe() { // from class: X.0HSf
                    @Override // X.InterfaceC2298131Eqe
                    public final void LIZIZ(View view, String str) {
                        Uri uriBuild = Uri.parse(str);
                        if (TextUtils.isEmpty(uriBuild.getScheme())) {
                            uriBuild = uriBuild.buildUpon().scheme("https").build();
                        }
                        Context context = view.getContext();
                        Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
                        intent.putExtra("com.android.browser.application_id", context.getPackageName());
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        } catch (ActivityNotFoundException unused) {
                        }
                    }
                };
            }
            if (builder.LJ == null) {
                builder.LJ = new C1GA6() { // from class: X.1GA7
                };
            }
            if (builder.imageSizeResolver == null) {
                builder.imageSizeResolver = new ImageSizeResolver() { // from class: X.1EtG
                    @Override // io.noties.markwon.image.ImageSizeResolver
                    public final Rect resolveImageSize(AsyncDrawable asyncDrawable) {
                        int iLIZ;
                        int iLIZ2;
                        ImageSize imageSize = asyncDrawable.getImageSize();
                        Rect bounds = asyncDrawable.getResult().getBounds();
                        int lastKnownCanvasWidth = asyncDrawable.getLastKnownCanvasWidth();
                        float lastKnowTextSize = asyncDrawable.getLastKnowTextSize();
                        if (imageSize == null) {
                            int iWidth = bounds.width();
                            if (iWidth > lastKnownCanvasWidth) {
                                return new Rect(0, 0, lastKnownCanvasWidth, (int) ((bounds.height() / (iWidth / lastKnownCanvasWidth)) + 0.5f));
                            }
                        } else {
                            ImageSize.Dimension dimension = imageSize.width;
                            ImageSize.Dimension dimension2 = imageSize.height;
                            float fWidth = bounds.width() / bounds.height();
                            if (dimension != null) {
                                if ("%".equals(dimension.unit)) {
                                    iLIZ = (int) ((lastKnownCanvasWidth * (dimension.value / 100.0f)) + 0.5f);
                                } else {
                                    iLIZ = LIZ(dimension, lastKnowTextSize);
                                }
                                if (dimension2 != null && !"%".equals(dimension2.unit)) {
                                    iLIZ2 = LIZ(dimension2, lastKnowTextSize);
                                } else {
                                    iLIZ2 = (int) ((iLIZ / fWidth) + 0.5f);
                                }
                                return new Rect(0, 0, iLIZ, iLIZ2);
                            }
                            if (dimension2 != null && !"%".equals(dimension2.unit)) {
                                int iLIZ3 = LIZ(dimension2, lastKnowTextSize);
                                return new Rect(0, 0, (int) ((iLIZ3 * fWidth) + 0.5f), iLIZ3);
                            }
                        }
                        return bounds;
                    }

                    public static int LIZ(ImageSize.Dimension dimension, float f) {
                        float f2;
                        if ("em".equals(dimension.unit)) {
                            f2 = dimension.value * f;
                        } else {
                            f2 = dimension.value;
                        }
                        return (int) (f2 + 0.5f);
                    }
                };
            }
            final MarkwonConfiguration markwonConfiguration = new MarkwonConfiguration(builder);
            return new C2299801EtL(this.LIZJ, new C2328751Fyw(c2300031Eti), new AbstractC2422201JlH() { // from class: X.1EtK
                /* JADX WARN: Type inference failed for: r3v0, types: [X.1Eqp] */
                @Override // X.AbstractC2422201JlH
                public final C2299691EtA LIZ() {
                    InterfaceC2298631ErS interfaceC2298631ErS = c2299781EtJ;
                    MarkwonConfiguration markwonConfiguration2 = markwonConfiguration;
                    ?? r3 = new RenderProps() { // from class: X.1Eqp
                        public final Map<Prop, Object> LIZ = new HashMap(3);

                        @Override // io.noties.markwon.RenderProps
                        public final <T> void LIZLLL(Prop<T> prop) {
                            ((HashMap) this.LIZ).remove(prop);
                        }

                        @Override // io.noties.markwon.RenderProps
                        public final <T> T LIZIZ(Prop<T> prop) {
                            return (T) ((HashMap) this.LIZ).get(prop);
                        }

                        @Override // io.noties.markwon.RenderProps
                        public final <T> T LIZ(Prop<T> prop, T t2) {
                            T t3 = (T) ((HashMap) this.LIZ).get(prop);
                            if (t3 != null) {
                                return t3;
                            }
                            return t2;
                        }

                        @Override // io.noties.markwon.RenderProps
                        public final <T> void LIZJ(Prop<T> prop, T t2) {
                            if (t2 == null) {
                                ((HashMap) this.LIZ).remove(prop);
                            } else {
                                ((HashMap) this.LIZ).put(prop, t2);
                            }
                        }
                    };
                    C2299781EtJ c2299781EtJ2 = (C2299781EtJ) interfaceC2298631ErS;
                    InterfaceC2327311Fwc c2299961Etb = c2299781EtJ2.LIZIZ;
                    if (c2299961Etb == null) {
                        c2299961Etb = new C2299961Etb();
                    }
                    return new C2299691EtA(markwonConfiguration2, r3, new C2299081EsB(), Collections.unmodifiableMap(c2299781EtJ2.LIZ), c2299961Etb);
                }
            }, Collections.unmodifiableList(arrayList), this.LJ, this.LIZLLL);
        }
        throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
    }

    public final C2299581Esz LIZIZ(AbstractMarkwonPlugin abstractMarkwonPlugin) {
        ((ArrayList) this.LIZIZ).add(abstractMarkwonPlugin);
        return this;
    }

    public C2299581Esz(Context context) {
        this.LIZ = context;
    }
}
