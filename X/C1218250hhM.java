package X;

import Y.AConsumerS113S0100000_26;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.xml.sax.ContentHandler;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/* renamed from: X.0hhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218250hhM {
    public static final /* synthetic */ int LIZ = 0;

    public static Spanned LIZ(String str, final C1218230hhK c1218230hhK) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str == null) {
            return spannableStringBuilder;
        }
        Spanned spannedFromHtml = Html.fromHtml(str, null, new Html.TagHandler() { // from class: X.1Fxm
            @Override // android.text.Html.TagHandler
            public final void handleTag(boolean z, String str2, Editable editable, XMLReader xMLReader) {
                if (editable != null && xMLReader != null) {
                    ContentHandler contentHandler = xMLReader.getContentHandler();
                    if (!StringsKt__StringsJVMKt.equals(str2, "custom", true)) {
                        return;
                    }
                    if (z) {
                        xMLReader.setContentHandler(new DefaultHandler(editable, xMLReader, contentHandler, c1218230hhK) { // from class: X.1Fxl
                            public final Editable LIZ;
                            public final Html.ImageGetter LIZIZ;
                            public final ContentHandler LIZJ;
                            public final XMLReader LIZLLL;
                            public final String LJ;

                            public static void LIZIZ(Editable editable2, Object obj) {
                                int length = editable2.length();
                                editable2.setSpan(obj, length, length, 17);
                            }

                            public static void LIZ(Editable editable2, Class cls, Object obj) {
                                Object obj2;
                                Object[] spans = editable2.getSpans(0, editable2.length(), cls);
                                Intrinsics.checkNotNull(spans);
                                if (spans.length != 0 && (obj2 = spans[spans.length - 1]) != null) {
                                    Object[] objArr = {obj};
                                    int spanStart = editable2.getSpanStart(obj2);
                                    editable2.removeSpan(obj2);
                                    int length = editable2.length();
                                    if (spanStart != length) {
                                        editable2.setSpan(objArr[0], spanStart, length, 33);
                                    }
                                }
                            }

                            @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
                            public final void characters(char[] ch, int i, int i2) {
                                char cCharAt;
                                Intrinsics.checkNotNullParameter(ch, "ch");
                                StringBuilder sb = new StringBuilder();
                                for (int i3 = 0; i3 < i2; i3++) {
                                    char c = ch[i3 + i];
                                    if (c != '\n' && c != ' ') {
                                        sb.append(c);
                                    } else {
                                        int length = sb.length();
                                        if (length == 0) {
                                            int length2 = this.LIZ.length();
                                            if (length2 != 0) {
                                                cCharAt = this.LIZ.charAt(length2 - 1);
                                            }
                                        } else {
                                            cCharAt = sb.charAt(length - 1);
                                        }
                                        if (cCharAt != ' ' && cCharAt != '\n') {
                                            sb.append(' ');
                                        }
                                    }
                                }
                                this.LIZ.append((CharSequence) sb);
                            }

                            @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
                            public final void endElement(String str3, String str4, String str5) {
                                XMLReader xMLReader2;
                                Object obj;
                                if (StringsKt__StringsJVMKt.equals(str4, "br", true)) {
                                    this.LIZ.append((CharSequence) "\n");
                                    return;
                                }
                                if (StringsKt__StringsJVMKt.equals(str4, "font", true)) {
                                    Editable editable2 = this.LIZ;
                                    Object[] spans = editable2.getSpans(0, editable2.length(), C2328051Fxo.class);
                                    Intrinsics.checkNotNull(spans);
                                    if (spans.length == 0) {
                                        obj = null;
                                    } else {
                                        obj = spans[spans.length - 1];
                                    }
                                    C2328051Fxo c2328051Fxo = (C2328051Fxo) obj;
                                    if (c2328051Fxo == null) {
                                        return;
                                    }
                                    Object[] objArr = {new ForegroundColorSpan(c2328051Fxo.LIZ)};
                                    int spanStart = editable2.getSpanStart(c2328051Fxo);
                                    editable2.removeSpan(c2328051Fxo);
                                    int length = editable2.length();
                                    if (spanStart == length) {
                                        return;
                                    }
                                    editable2.setSpan(objArr[0], spanStart, length, 33);
                                    return;
                                }
                                if (StringsKt__StringsJVMKt.equals(str4, "u", true)) {
                                    LIZ(this.LIZ, C2328101Fxt.class, new UnderlineSpan());
                                    return;
                                }
                                if (StringsKt__StringsJVMKt.equals(str4, "i", true)) {
                                    LIZ(this.LIZ, C2328081Fxr.class, new StyleSpan(2));
                                    return;
                                }
                                if (StringsKt__StringsJVMKt.equals(str4, "b", true)) {
                                    LIZ(this.LIZ, C2328071Fxq.class, new StyleSpan(1));
                                    return;
                                }
                                if (StringsKt__StringsJVMKt.equals(str4, "small", true)) {
                                    LIZ(this.LIZ, C2328091Fxs.class, new RelativeSizeSpan(0.8f));
                                    return;
                                }
                                if (StringsKt__StringsJVMKt.equals(str4, "big", true)) {
                                    LIZ(this.LIZ, C2328061Fxp.class, new RelativeSizeSpan(1.25f));
                                } else {
                                    if (!StringsKt__StringsJVMKt.equals(str4, "custom", true) || (xMLReader2 = this.LIZLLL) == null) {
                                        return;
                                    }
                                    xMLReader2.setContentHandler(this.LIZJ);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(editable, "spannableStringBuilder");
                                this.LIZ = editable;
                                this.LIZIZ = imageGetter;
                                this.LIZJ = contentHandler;
                                this.LIZLLL = xMLReader;
                                this.LJ = "PandaHtmlToSpannedConverter";
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
                            /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
                            /* JADX WARN: Type inference failed for: r10v4 */
                            /* JADX WARN: Type inference failed for: r10v5, types: [int] */
                            @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void startElement(java.lang.String r12, java.lang.String r13, java.lang.String r14, org.xml.sax.Attributes r15) {
                                /*
                                    Method dump skipped, instructions count: 315
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C2328021Fxl.startElement(java.lang.String, java.lang.String, java.lang.String, org.xml.sax.Attributes):void");
                            }
                        });
                    } else {
                        xMLReader.setContentHandler(contentHandler);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }

    public static Disposable LIZIZ(final DmtTextView dmtTextView, String str) {
        if (str != null && dmtTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<custom>");
            sb.append(str);
            sb.append("</custom>");
            final String strRelease = StringBuilderCache.release(sb);
            return Observable.create(new ObservableOnSubscribe() { // from class: X.0hhL
                /* JADX WARN: Type inference failed for: r1v0, types: [X.0hhK] */
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Spanned> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    String str2 = strRelease;
                    final TextView textView = dmtTextView;
                    emitter.onNext(C1218250hhM.LIZ(str2, new Html.ImageGetter() { // from class: X.0hhK
                        /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
                        /* JADX WARN: Removed duplicated region for block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                        @Override // android.text.Html.ImageGetter
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final android.graphics.drawable.Drawable getDrawable(java.lang.String r10) {
                            /*
                                r9 = this;
                                android.widget.TextView r0 = r1
                                android.content.Context r2 = r0.getContext()
                                java.lang.String r7 = "getBitmapFromUri : "
                                r6 = 0
                                if (r10 == 0) goto L7a
                                if (r2 == 0) goto L7a
                                android.net.Uri r0 = android.net.Uri.parse(r10)
                                com.facebook.imagepipeline.request.ImageRequestBuilder r0 = com.facebook.imagepipeline.request.ImageRequestBuilder.newBuilderWithSource(r0)     // Catch: java.lang.Throwable -> L4e
                                com.facebook.imagepipeline.request.ImageRequest r1 = r0.build()     // Catch: java.lang.Throwable -> L4e
                                com.facebook.imagepipeline.core.ImagePipeline r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()     // Catch: java.lang.Throwable -> L4e
                                com.facebook.datasource.DataSource r8 = r0.fetchDecodedImage(r1, r2)     // Catch: java.lang.Throwable -> L4e
                                java.lang.Object r5 = X.C1880780yvx.LIZIZ(r8)     // Catch: java.lang.Throwable -> L4b
                                com.facebook.common.references.CloseableReference r5 = (com.facebook.common.references.CloseableReference) r5     // Catch: java.lang.Throwable -> L4b
                                if (r5 == 0) goto L2a
                                goto L2c
                            L2a:
                                r1 = r6
                                goto L32
                            L2c:
                                java.lang.Object r1 = r5.get()     // Catch: java.lang.Throwable -> L49
                                com.facebook.imagepipeline.image.CloseableImage r1 = (com.facebook.imagepipeline.image.CloseableImage) r1     // Catch: java.lang.Throwable -> L49
                            L32:
                                boolean r0 = r1 instanceof com.facebook.imagepipeline.image.CloseableBitmap     // Catch: java.lang.Throwable -> L49
                                if (r0 == 0) goto L7c
                                com.facebook.imagepipeline.image.CloseableBitmap r1 = (com.facebook.imagepipeline.image.CloseableBitmap) r1     // Catch: java.lang.Throwable -> L49
                                android.graphics.Bitmap r2 = r1.getUnderlyingBitmap()     // Catch: java.lang.Throwable -> L49
                                android.graphics.Bitmap$Config r1 = r2.getConfig()     // Catch: java.lang.Throwable -> L49
                                boolean r0 = r2.isMutable()     // Catch: java.lang.Throwable -> L49
                                android.graphics.Bitmap r1 = r2.copy(r1, r0)     // Catch: java.lang.Throwable -> L49
                                goto L7d
                            L49:
                                r4 = move-exception
                                goto L51
                            L4b:
                                r4 = move-exception
                                r5 = r6
                                goto L51
                            L4e:
                                r4 = move-exception
                                r8 = r6
                                r5 = r6
                            L51:
                                java.lang.String r3 = "c.s.a.u.aw.pr.pan.ut.pan31"
                                java.lang.String r2 = "gbitfuri"
                                java.lang.String r1 = "java/lang/Throwable"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L70
                                java.lang.String r1 = "PandaHtml"
                                java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L70
                                java.lang.String r0 = O.O.C(r7, r0)     // Catch: java.lang.Throwable -> L70
                                com.ss.android.ugc.aweme.profile.panda.utils.PandaLog.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> L70
                                com.facebook.common.references.CloseableReference.closeSafely(r5)
                                if (r8 == 0) goto L7a
                                r1 = r6
                                goto L80
                            L70:
                                r0 = move-exception
                                com.facebook.common.references.CloseableReference.closeSafely(r5)
                                if (r8 == 0) goto L79
                                r8.close()
                            L79:
                                throw r0
                            L7a:
                                r1 = r6
                                goto L83
                            L7c:
                                r1 = r6
                            L7d:
                                com.facebook.common.references.CloseableReference.closeSafely(r5)
                            L80:
                                r8.close()
                            L83:
                                if (r1 == 0) goto L9a
                                boolean r0 = r1.isRecycled()
                                if (r0 != 0) goto L9a
                                android.graphics.drawable.BitmapDrawable r6 = new android.graphics.drawable.BitmapDrawable
                                android.widget.TextView r0 = r1
                                android.content.Context r0 = r0.getContext()
                                android.content.res.Resources r0 = r0.getResources()
                                r6.<init>(r0, r1)
                            L9a:
                                return r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1218230hhK.getDrawable(java.lang.String):android.graphics.drawable.Drawable");
                        }
                    }));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS904S0100000_20((TextView) dmtTextView, 285), 29), new AConsumerS113S0100000_26(AFLambdaS367S0000000_13.get$arr$(181), 29));
        }
        return null;
    }
}
