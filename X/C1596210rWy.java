package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPieceGift;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPieceTextImage;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.message.SchemaInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IGiftImageGetter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0rWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596210rWy implements AnonymousClass0671 {
    public static final C1596210rWy LIZIZ = new C1596210rWy();
    public static final C1596270rX4 LIZJ;
    public static final Set<InterfaceC1586970rI4> LIZLLL;
    public static final C07SB LJ;
    public static final List<InterfaceC1596400rXH> LJFF;
    public static final C1445900ncX LJI;

    /* JADX WARN: Type inference failed for: r0v10, types: [X.07SB] */
    static {
        HashSet hashSet = new HashSet();
        LIZLLL = hashSet;
        hashSet.add(new InterfaceC1586970rI4() { // from class: X.0rHv
            /* JADX WARN: Type inference failed for: r0v6, types: [X.0rHq] */
            @Override // X.InterfaceC1586970rI4
            public final List<CharacterStyle> LIZ(RenderPiece renderPiece, Drawable drawable) {
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                final InterfaceC1581150r8g clickAction = renderPiece.getClickAction();
                if (clickAction != null) {
                    ArrayList arrayList = new ArrayList();
                    if (clickAction instanceof InterfaceC1586860rHt) {
                        arrayList.add(new C1586780rHl(new InterfaceC1586860rHt() { // from class: X.0rHq
                            @Override // X.InterfaceC1586860rHt
                            public final SchemaInfo LIZIZ() {
                                return ((InterfaceC1586860rHt) clickAction).LIZIZ();
                            }
                        }));
                        return arrayList;
                    }
                    if (clickAction instanceof InterfaceC1587600rJ5) {
                        arrayList.add(new C1586850rHs((InterfaceC1587600rJ5) clickAction) { // from class: X.0rHu
                            public final InterfaceC1587600rJ5 d;

                            {
                                super(interfaceC1587600rJ5);
                                this.d = interfaceC1587600rJ5;
                            }
                        });
                        return arrayList;
                    }
                    arrayList.add(new C1586850rHs(clickAction));
                    return arrayList;
                }
                return null;
            }
        });
        hashSet.add(new InterfaceC1586970rI4() { // from class: X.0rWm
            @Override // X.InterfaceC1586970rI4
            public final List<CharacterStyle> LIZ(RenderPiece renderPiece, Drawable drawable) {
                ITextPieceTextImage iTextPieceTextImage;
                final NinePatchDrawable ninePatchDrawable;
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                if (renderPiece.getType() == PieceType.IMAGE.getPieceType()) {
                    ITextPieceImage imageValue = renderPiece.getImageValue();
                    if (!(imageValue instanceof ITextPieceTextImage) || (iTextPieceTextImage = (ITextPieceTextImage) imageValue) == null || iTextPieceTextImage.getTextType() != 5 || !(drawable instanceof NinePatchDrawable) || (ninePatchDrawable = (NinePatchDrawable) drawable) == null) {
                        return null;
                    }
                    final String textContent = iTextPieceTextImage.getTextContent();
                    Intrinsics.checkNotNullExpressionValue(textContent, "getTextContent(...)");
                    final int textColor = iTextPieceTextImage.getTextColor();
                    final float minimumHeight = ninePatchDrawable.getMinimumHeight() * iTextPieceTextImage.getTextSizeRate();
                    return CollectionsKt__CollectionsJVMKt.listOf(new C1597150rYU(ninePatchDrawable, textContent, textColor, minimumHeight) { // from class: X.0rYb
                        public static final Paint g;
                        public final NinePatchDrawable b;
                        public final String c;
                        public final int d;
                        public final float e;
                        public final Rect f;

                        static {
                            Paint paint = new Paint();
                            paint.setTextAlign(Paint.Align.LEFT);
                            paint.setAntiAlias(true);
                            paint.setStyle(Paint.Style.FILL_AND_STROKE);
                            paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                            g = paint;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(ninePatchDrawable);
                            Intrinsics.checkNotNullParameter(ninePatchDrawable, "drawable");
                            Intrinsics.checkNotNullParameter(textContent, "content");
                            this.b = ninePatchDrawable;
                            this.c = textContent;
                            this.d = textColor;
                            this.e = minimumHeight;
                            Rect rect = new Rect();
                            this.f = rect;
                            ninePatchDrawable.getPadding(rect);
                            Rect rect2 = new Rect();
                            Paint paint = g;
                            paint.setTextSize(minimumHeight);
                            paint.getTextBounds(textContent, 0, textContent.length(), rect2);
                            ninePatchDrawable.getBounds().right += Math.max(0, rect2.width() - ((ninePatchDrawable.getBounds().width() - rect.left) - rect.right));
                        }

                        @Override // X.C1597000rYF, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                        public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                            canvas.save();
                            canvas.translate(f, LIZIZ(i4, paint));
                            Paint paint2 = g;
                            paint2.setTextSize(this.e);
                            paint2.setColor(this.d);
                            canvas.drawText(this.c, this.f.left, ((this.b.getIntrinsicHeight() / 2) + ((paint2.getFontMetrics().descent - paint2.getFontMetrics().ascent) / 2)) - paint2.getFontMetrics().descent, paint2);
                            canvas.restore();
                        }
                    });
                }
                return null;
            }
        });
        C1596270rX4 c1596270rX4 = new C1596270rX4();
        LIZJ = c1596270rX4;
        c1596270rX4.LIZIZ(new AbstractC1596410rXI() { // from class: X.0rWz
            {
                PieceType pieceType = PieceType.GIFT;
            }

            @Override // X.AbstractC1596410rXI
            public final C1596330rXA LIZ(String currentPieceStr, SpannableString spannable, ITextFormat iTextFormat, C1587540rIz parseConfig, RenderPiece renderPiece, int i, InterfaceC1596510rXS interfaceC1596510rXS) throws JSONException {
                IImageModel giftImage;
                float scale;
                C1597000rYF c1597000rYF;
                Intrinsics.checkNotNullParameter(currentPieceStr, "currentPieceStr");
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(parseConfig, "parseConfig");
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                ITextPieceGift giftValue = renderPiece.getGiftValue();
                if (giftValue != null) {
                    long giftId = giftValue.getGiftId();
                    if (ServiceManager.getService(IGiftImageGetter.class) != null && (giftImage = ((IGiftImageGetter) ServiceManager.LJIIJ(IGiftImageGetter.class)).getGiftImage(giftId)) != null) {
                        int iLJJIIZ = (int) (C1621630sBy.LJJIIZ() * 16.0f);
                        if (interfaceC1596510rXS != null) {
                            scale = interfaceC1596510rXS.getScale();
                        } else {
                            scale = 0.0f;
                        }
                        String strLJJL = ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJL(giftImage);
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) currentPieceStr, " . ", 0, false, 6, (Object) null) + i;
                        int i2 = iIndexOf$default + 3;
                        if (TextUtils.isEmpty(strLJJL)) {
                            C1596460rXN c1596460rXN = new C1596460rXN();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannable, c1596460rXN, iIndexOf$default, i2, 33);
                            return new C1596330rXA(iIndexOf$default, i2, renderPiece, giftImage, iLJJIIZ, iLJJIIZ, scale, c1596460rXN);
                        }
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJJL);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                            long width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() * 4 * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
                            Float value = new SettingKey<Float>() { // from class: X.01k1
                                {
                                    Float.valueOf(1.0f);
                                }
                            }.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            if (width > ((long) (1048576 * value.floatValue()))) {
                                C1591440rPH.LIZIZ.LJIIIIZZ++;
                                List<String> urls = giftImage.getUrls();
                                Intrinsics.checkNotNullExpressionValue(urls, "<get-urls>(...)");
                                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls);
                                C944720aaB c944720aaBLIZ = C1591440rPH.LIZ(null, "ttlive_text_render_engine_gift_all");
                                c944720aaBLIZ.LJI(width, "gift_giant_resource_size");
                                if (objFirstOrNull == null) {
                                    objFirstOrNull = "null";
                                }
                                c944720aaBLIZ.LJIIIIZZ(objFirstOrNull, "url");
                                c944720aaBLIZ.LIZ().LIZ();
                            }
                        }
                        int iLIZ = (int) C1589320rLr.LIZ(iLJJIIZ, scale);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled() && spannable.length() != 0 && iIndexOf$default >= 0 && iIndexOf$default <= spannable.length() && iIndexOf$default <= i2) {
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(C1621630sBy.LJI().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                            bitmapDrawable.setBounds(0, 0, iLIZ, iLIZ);
                            if (spannable instanceof C1596490rXQ) {
                                c1597000rYF = new C1597000rYF(bitmapDrawable) { // from class: X.0XVz
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(bitmapDrawable);
                                        Intrinsics.checkNotNullParameter(bitmapDrawable, "drawable");
                                    }

                                    @Override // X.C1597000rYF, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                                    public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                                        Intrinsics.checkNotNullParameter(paint, "paint");
                                        Drawable drawable = getDrawable();
                                        if (drawable instanceof BitmapDrawable) {
                                            BitmapDrawable bitmapDrawable2 = (BitmapDrawable) drawable;
                                            if (bitmapDrawable2.getBitmap() != null && !bitmapDrawable2.getBitmap().isRecycled()) {
                                                canvas.save();
                                                bitmapDrawable2.draw(canvas);
                                                canvas.restore();
                                                return;
                                            }
                                            return;
                                        }
                                        canvas.save();
                                        drawable.draw(canvas);
                                        canvas.restore();
                                    }
                                };
                            } else {
                                c1597000rYF = new C1597000rYF(bitmapDrawable);
                            }
                            spannable.setSpan(c1597000rYF, iIndexOf$default, i2, 33);
                        }
                    }
                }
                return null;
            }
        });
        c1596270rX4.LIZIZ(new AbstractC1596410rXI() { // from class: X.0rXE
            @Override // X.AbstractC1596410rXI
            public final C1596330rXA LIZ(String currentPieceStr, SpannableString spannable, ITextFormat iTextFormat, C1587540rIz parseConfig, RenderPiece renderPiece, int i, InterfaceC1596510rXS interfaceC1596510rXS) {
                Intrinsics.checkNotNullParameter(currentPieceStr, "currentPieceStr");
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(parseConfig, "parseConfig");
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                return null;
            }

            {
                PieceType pieceType = PieceType.HEART;
            }
        });
        c1596270rX4.LIZIZ(C1596230rX0.LIZIZ);
        c1596270rX4.LIZIZ(new AbstractC1596410rXI() { // from class: X.0rXB
            {
                PieceType pieceType = PieceType.PATTERN_REF;
            }

            @Override // X.AbstractC1596410rXI
            public final C1596330rXA LIZ(String currentPieceStr, SpannableString spannable, ITextFormat iTextFormat, C1587540rIz parseConfig, RenderPiece renderPiece, int i, InterfaceC1596510rXS interfaceC1596510rXS) {
                Intrinsics.checkNotNullParameter(currentPieceStr, "currentPieceStr");
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(parseConfig, "parseConfig");
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                int iLIZIZ = C1590890rOO.LIZIZ(renderPiece.getType(), renderPiece.getFormat(), iTextFormat, parseConfig);
                spannable.setSpan(new ForegroundColorSpan(iLIZIZ), i, currentPieceStr.length() + i, 17);
                return null;
            }
        });
        c1596270rX4.LIZIZ(new AbstractC1596410rXI() { // from class: X.0rX8
            {
                PieceType pieceType = PieceType.STRING;
            }

            @Override // X.AbstractC1596410rXI
            public final C1596330rXA LIZ(String currentPieceStr, SpannableString spannable, ITextFormat iTextFormat, C1587540rIz parseConfig, RenderPiece renderPiece, int i, InterfaceC1596510rXS interfaceC1596510rXS) {
                String schemaUrl;
                Intrinsics.checkNotNullParameter(currentPieceStr, "currentPieceStr");
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(parseConfig, "parseConfig");
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                spannable.setSpan(new ForegroundColorSpan(C1590890rOO.LIZIZ(renderPiece.getType(), renderPiece.getFormat(), iTextFormat, parseConfig)), i, currentPieceStr.length() + i, 17);
                final SchemaInfo convertedSchema = renderPiece.getConvertedSchema();
                SchemaInfo convertedSchema2 = renderPiece.getConvertedSchema();
                if (convertedSchema2 != null) {
                    schemaUrl = convertedSchema2.getSchemaUrl();
                } else {
                    schemaUrl = null;
                }
                if (convertedSchema != null && schemaUrl != null) {
                    renderPiece.setClickAction(new InterfaceC1586860rHt() { // from class: X.0rXV
                        @Override // X.InterfaceC1586860rHt
                        public final SchemaInfo LIZIZ() {
                            return convertedSchema;
                        }
                    });
                }
                C1596270rX4 c1596270rX42 = C1596210rWy.LIZJ;
                int length = currentPieceStr.length() + i;
                c1596270rX42.getClass();
                C1596270rX4.LIZ(i, length, null, spannable, renderPiece);
                return null;
            }
        });
        c1596270rX4.LIZIZ(new AbstractC1596410rXI() { // from class: X.0rXF
            {
                PieceType pieceType = PieceType.UNKNOWN;
            }

            @Override // X.AbstractC1596410rXI
            public final C1596330rXA LIZ(String currentPieceStr, SpannableString spannable, ITextFormat iTextFormat, C1587540rIz parseConfig, RenderPiece renderPiece, int i, InterfaceC1596510rXS interfaceC1596510rXS) {
                Intrinsics.checkNotNullParameter(currentPieceStr, "currentPieceStr");
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(parseConfig, "parseConfig");
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                return null;
            }
        });
        c1596270rX4.LIZIZ(new AbstractC1596410rXI() { // from class: X.0rX6
            {
                PieceType pieceType = PieceType.USER;
            }

            @Override // X.AbstractC1596410rXI
            public final C1596330rXA LIZ(String currentPieceStr, SpannableString spannable, ITextFormat iTextFormat, C1587540rIz parseConfig, RenderPiece renderPiece, int i, InterfaceC1596510rXS interfaceC1596510rXS) {
                final IBaseUser user;
                Intrinsics.checkNotNullParameter(currentPieceStr, "currentPieceStr");
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(parseConfig, "parseConfig");
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                spannable.setSpan(new ForegroundColorSpan(C1590890rOO.LIZIZ(renderPiece.getType(), renderPiece.getFormat(), iTextFormat, parseConfig)), i, currentPieceStr.length() + i, 17);
                if (renderPiece.getClickAction() == null) {
                    final SchemaInfo convertedSchema = renderPiece.getConvertedSchema();
                    if (convertedSchema != null) {
                        renderPiece.setClickAction(new InterfaceC1586860rHt() { // from class: X.0rXW
                            @Override // X.InterfaceC1586860rHt
                            public final SchemaInfo LIZIZ() {
                                return convertedSchema;
                            }
                        });
                    } else {
                        ITextPieceUser userValue = renderPiece.getUserValue();
                        if (userValue != null && (user = userValue.getUser()) != null) {
                            renderPiece.setClickAction(new InterfaceC1587600rJ5() { // from class: X.0rWn
                                @Override // X.InterfaceC1587600rJ5
                                public final IBaseUser getUser() {
                                    return user;
                                }
                            });
                        }
                    }
                }
                C1596270rX4 c1596270rX42 = C1596210rWy.LIZJ;
                int length = currentPieceStr.length() + i;
                c1596270rX42.getClass();
                C1596270rX4.LIZ(i, length, null, spannable, renderPiece);
                return null;
            }
        });
        LJ = new Object() { // from class: X.07SB
        };
        ArrayList arrayList = new ArrayList();
        LJFF = arrayList;
        arrayList.add(new InterfaceC1596400rXH() { // from class: X.0rX7
            @Override // X.InterfaceC1596400rXH
            public final boolean LIZJ(ITextPieceImage image) {
                Intrinsics.checkNotNullParameter(image, "image");
                if (image.getResourceType() == ITextPieceImage.ResourceType.Local) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1596400rXH
            public final Drawable LIZ(ITextPieceImage image, float f) {
                Intrinsics.checkNotNullParameter(image, "image");
                return LIZLLL(image, f);
            }

            public static Drawable LIZLLL(ITextPieceImage iTextPieceImage, float f) {
                int width;
                int height;
                Context contextLJI = C1621630sBy.LJI();
                int localResId = iTextPieceImage.getLocalResId();
                int width2 = iTextPieceImage.getWidth();
                int height2 = iTextPieceImage.getHeight();
                WeakHashMap<Integer, Bitmap> weakHashMap = C1596520rXT.LIZ;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = weakHashMap.get(Integer.valueOf(localResId));
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap == null || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.isRecycled()) {
                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(contextLJI.getResources(), localResId);
                    if (bitmapDecodeResource != null) {
                        if (width2 <= 0) {
                            width2 = bitmapDecodeResource.getWidth();
                        }
                        if (height2 <= 0) {
                            height2 = bitmapDecodeResource.getHeight();
                        }
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDecodeResource, width2, height2, false);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != null) {
                            weakHashMap.put(Integer.valueOf(localResId), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                        }
                    }
                    return null;
                }
                if (iTextPieceImage.getWidth() <= 0) {
                    width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth();
                } else {
                    width = iTextPieceImage.getWidth();
                }
                if (iTextPieceImage.getHeight() <= 0) {
                    height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight();
                } else {
                    height = iTextPieceImage.getHeight();
                }
                int iLIZ = (int) C1589320rLr.LIZ(width, f);
                int iLIZ2 = (int) C1589320rLr.LIZ(height, f);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(C1621630sBy.LJIJI(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                bitmapDrawable.setBounds(0, 0, iLIZ, iLIZ2);
                return bitmapDrawable;
            }

            @Override // X.InterfaceC1596400rXH
            public final void LIZIZ(ITextPieceImage image, float f, Function1<? super Drawable, Unit> callback) {
                Intrinsics.checkNotNullParameter(image, "image");
                Intrinsics.checkNotNullParameter(callback, "callback");
                callback.invoke(LIZLLL(image, f));
            }
        });
        arrayList.add(new InterfaceC1596400rXH() { // from class: X.0rWx
            @Override // X.InterfaceC1596400rXH
            public final boolean LIZJ(ITextPieceImage image) {
                IImageModel imageModel;
                Intrinsics.checkNotNullParameter(image, "image");
                if (image.getResourceType() != ITextPieceImage.ResourceType.NetWork || (imageModel = image.getImageModel()) == null || !imageModel.isAnimated()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1596400rXH
            public final Drawable LIZ(ITextPieceImage image, float f) {
                int width;
                int height;
                float width2;
                Intrinsics.checkNotNullParameter(image, "image");
                IImageModel imageModel = image.getImageModel();
                try {
                    Drawable drawableLJ = LiveImageUtils.LJ(true, imageModel);
                    if (drawableLJ != null) {
                        if (imageModel != null) {
                            width = imageModel.getWidth();
                        } else {
                            width = 0;
                        }
                        if (width > 0) {
                            if (imageModel != null) {
                                height = imageModel.getHeight();
                            } else {
                                height = 0;
                            }
                            if (height > 0) {
                                float height2 = 0.0f;
                                if (imageModel == null) {
                                    width2 = 0.0f;
                                } else {
                                    width2 = imageModel.getWidth();
                                }
                                float fLIZ = C1589320rLr.LIZ(C1587880rJX.LIZ() * width2, f);
                                if (imageModel != null) {
                                    height2 = imageModel.getHeight();
                                }
                                drawableLJ.setBounds(0, 0, (int) fLIZ, (int) C1589320rLr.LIZ(C1587880rJX.LIZ() * height2, f));
                                return drawableLJ;
                            }
                            return null;
                        }
                        return null;
                    }
                    return null;
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.tex9.ima.net41", "losy", "java/lang/RuntimeException", ProfileManager.VERSION);
                    C1591440rPH.LIZJ("NetWorkGifImageLoader", imageModel, e);
                    return null;
                }
            }

            @Override // X.InterfaceC1596400rXH
            public final void LIZIZ(ITextPieceImage image, float f, Function1<? super Drawable, Unit> callback) {
                Intrinsics.checkNotNullParameter(image, "image");
                Intrinsics.checkNotNullParameter(callback, "callback");
                callback.invoke(LIZ(image, f));
            }
        });
        arrayList.add(new InterfaceC1596400rXH() { // from class: X.0rX5
            @Override // X.InterfaceC1596400rXH
            public final boolean LIZJ(ITextPieceImage image) {
                IImageModel imageModel;
                Intrinsics.checkNotNullParameter(image, "image");
                if (image.getResourceType() != ITextPieceImage.ResourceType.NetWork || (imageModel = image.getImageModel()) == null || !imageModel.isResizableImg()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1596400rXH
            public final Drawable LIZ(ITextPieceImage image, float f) {
                float scaleY;
                NinePatchDrawable first;
                Intrinsics.checkNotNullParameter(image, "image");
                String strLJJL = ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJL(image.getImageModel());
                ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                if (image.getScaleY() > 0.0f) {
                    scaleY = image.getScaleY();
                } else {
                    scaleY = C1621630sBy.LJIJI().getDisplayMetrics().density / 3.0f;
                }
                Pair<NinePatchDrawable, Bitmap> localResizableDrawable = companion.getLocalResizableDrawable(null, strLJJL, C1589320rLr.LIZ(scaleY, f));
                if (localResizableDrawable != null && (first = localResizableDrawable.getFirst()) != null) {
                    return first;
                }
                C1591440rPH.LIZJ("NetWorkResizableImageLoader", image.getImageModel(), null);
                return null;
            }

            @Override // X.InterfaceC1596400rXH
            public final void LIZIZ(ITextPieceImage image, float f, final Function1<? super Drawable, Unit> callback) {
                float scaleY;
                Intrinsics.checkNotNullParameter(image, "image");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final IImageModel imageModel = image.getImageModel();
                if (imageModel != null && imageModel.getUrls() != null && !imageModel.getUrls().isEmpty()) {
                    ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                    InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0rXG
                        @Override // X.InterfaceC1606730rnw
                        public final void onFail() {
                            getClass();
                            C1591440rPH.LIZJ("NetWorkResizableImageLoader", imageModel, null);
                            callback.invoke(null);
                        }

                        @Override // X.InterfaceC1606730rnw
                        public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                            Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                            callback.invoke(ninePatchDrawable);
                        }
                    };
                    if (image.getScaleY() > 0.0f) {
                        scaleY = image.getScaleY();
                    } else {
                        scaleY = C1621630sBy.LJIJI().getDisplayMetrics().density / 3.0f;
                    }
                    float fLIZ = C1589320rLr.LIZ(scaleY, f);
                    companion.getClass();
                    ResizableImageLoader.Companion.LIZ(null, imageModel, interfaceC1606730rnw, fLIZ);
                    return;
                }
                C1591440rPH.LIZLLL(imageModel, "NetWorkResizableImageLoader");
                callback.invoke(null);
            }
        });
        arrayList.add(new C1596250rX2());
        LJI = new C1445900ncX();
    }

    public static InterfaceC1596400rXH LIZJ(ITextPieceImage imagePiece) {
        Integer numValueOf;
        String str;
        List<String> urls;
        Intrinsics.checkNotNullParameter(imagePiece, "imagePiece");
        Iterator it = ((ArrayList) LJFF).iterator();
        while (it.hasNext()) {
            InterfaceC1596400rXH interfaceC1596400rXH = (InterfaceC1596400rXH) it.next();
            if (interfaceC1596400rXH.LIZJ(imagePiece)) {
                return interfaceC1596400rXH;
            }
        }
        IImageModel imageModel = imagePiece.getImageModel();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image error, unknown loader, image type is ");
        if (imageModel != null) {
            numValueOf = Integer.valueOf(imageModel.getImageType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", urls is ");
        if (imageModel != null && (urls = imageModel.getUrls()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        } else {
            str = null;
        }
        sb.append(str);
        C1591440rPH.LIZIZ(StringBuilderCache.release(sb));
        C1591440rPH.LIZIZ.LJI++;
        return null;
    }

    public static C1586890rHw LIZIZ(IText iText, C1587540rIz c1587540rIz) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1586890rHw c1586890rHwLIZ = C1596170rWu.LIZ(iText, c1587540rIz);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1590970rOW c1590970rOW = C1591440rPH.LIZIZ;
        c1590970rOW.LIZ++;
        c1590970rOW.LIZIZ += jCurrentTimeMillis2;
        if (c1586890rHwLIZ.LIZ.isEmpty()) {
            String key = iText.getKey();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("text decode empty, patternKey is ");
            sb.append(key);
            C1591440rPH.LIZIZ(StringBuilderCache.release(sb));
            c1590970rOW.LIZJ++;
        }
        return c1586890rHwLIZ;
    }

    public static C1596420rXJ LIZ(C1586890rHw c1586890rHw, InterfaceC1596510rXS interfaceC1596510rXS, boolean z) {
        C1596420rXJ c1596420rXJ;
        SpannableString spannableString;
        String str;
        SpannableString spannableString2;
        float scale;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1596270rX4 c1596270rX4 = LIZJ;
        c1596270rX4.getClass();
        if (c1586890rHw != null && c1586890rHw.LIZ.size() != 0) {
            ITextFormat iTextFormat = c1586890rHw.LIZJ;
            C1587540rIz parseConfig = c1586890rHw.LIZIZ;
            if (parseConfig != null) {
                Intrinsics.checkNotNull(parseConfig);
            } else {
                parseConfig = C1590890rOO.LIZ();
                Intrinsics.checkNotNull(parseConfig);
            }
            StringBuilder sb = new StringBuilder();
            Iterator<RenderPiece> it = c1586890rHw.LIZ.iterator();
            while (it.hasNext()) {
                sb.append(it.next().getText());
            }
            if (z) {
                final String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                spannableString = new SpannableString(string) { // from class: X.0rXQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(string);
                        Intrinsics.checkNotNullParameter(string, "source");
                    }
                };
            } else {
                spannableString = new SpannableString(sb.toString());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C1590890rOO.LIZIZ(PieceType.STRING.getPieceType(), null, iTextFormat, parseConfig)), 0, spannableString.length(), 18);
            ArrayList arrayList = new ArrayList();
            int length = 0;
            for (RenderPiece renderPiece : c1586890rHw.LIZ) {
                String currentPieceStr = renderPiece.getText();
                AbstractC1596410rXI abstractC1596410rXI = (AbstractC1596410rXI) ((HashMap) c1596270rX4.LIZ).get(Integer.valueOf(renderPiece.getType()));
                if (abstractC1596410rXI != null) {
                    Intrinsics.checkNotNullParameter(currentPieceStr, "currentPieceStr");
                    Intrinsics.checkNotNullParameter(parseConfig, "parseConfig");
                    str = currentPieceStr;
                    spannableString2 = spannableString;
                    C1596330rXA c1596330rXALIZ = abstractC1596410rXI.LIZ(str, spannableString, iTextFormat, parseConfig, renderPiece, length, interfaceC1596510rXS);
                    if (c1596330rXALIZ != null) {
                        arrayList.add(c1596330rXALIZ);
                    }
                } else {
                    str = currentPieceStr;
                    spannableString2 = spannableString;
                }
                renderPiece.getFormat();
                ITextFormat format = renderPiece.getFormat();
                if (format != null) {
                    int weight = format.getWeight();
                    if (weight >= 700) {
                        if (format.isItalic()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new StyleSpan(3), length, str.length() + length, 33);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new StyleSpan(1), length, str.length() + length, 33);
                        }
                    } else if (weight > 0) {
                        if (format.isItalic()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new StyleSpan(2), length, str.length() + length, 33);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new StyleSpan(0), length, str.length() + length, 33);
                        }
                    }
                    int fontSize = format.getFontSize();
                    if (fontSize > 0) {
                        float f = fontSize;
                        if (interfaceC1596510rXS != null) {
                            scale = interfaceC1596510rXS.getScale();
                        } else {
                            scale = 0.0f;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new AbsoluteSizeSpan((int) C1589320rLr.LIZ(f, scale), true), length, str.length() + length, 33);
                    }
                }
                spannableString = spannableString2;
                length = str.length() + length;
            }
            c1596420rXJ = new C1596420rXJ(spannableString, arrayList);
        } else {
            c1596420rXJ = new C1596420rXJ(new SpannableString(""), new ArrayList());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1590970rOW c1590970rOW = C1591440rPH.LIZIZ;
        c1590970rOW.LIZLLL++;
        c1590970rOW.LJ += jCurrentTimeMillis2;
        if (c1596420rXJ.LIZ.length() == 0) {
            C1591440rPH.LIZIZ("span create empty");
            c1590970rOW.LJFF++;
        }
        return c1596420rXJ;
    }

    public final void LJ(IText text, C1587540rIz c1587540rIz, InterfaceC1596510rXS rendConfig, InterfaceC1596470rXO callBack) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(rendConfig, "rendConfig");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LIZLLL(LIZIZ(text, c1587540rIz), rendConfig, callBack, false);
    }

    public final void LIZLLL(C1586890rHw renderText, InterfaceC1596510rXS rendConfig, final InterfaceC1596470rXO callBack, boolean z) {
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        Intrinsics.checkNotNullParameter(rendConfig, "rendConfig");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C1596420rXJ c1596420rXJLIZ = LIZ(renderText, rendConfig, z);
        if (c1596420rXJLIZ.LIZIZ.isEmpty()) {
            SpannableString spannableString = c1596420rXJLIZ.LIZ;
            C1596560rXX c1596560rXX = new C1596560rXX();
            List<RenderPiece> list = renderText.LIZ;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext() && ((RenderPiece) it.next()).getImageValue() == null) {
                }
            }
            callBack.LIZJ(spannableString, c1596560rXX);
            return;
        }
        InterfaceC1596500rXR interfaceC1596500rXR = new InterfaceC1596500rXR() { // from class: X.0rXK
            @Override // X.InterfaceC1596500rXR
            public final void LIZ(IImageModel iImageModel) {
                if (iImageModel != null) {
                    callBack.LIZ(iImageModel);
                }
            }

            @Override // X.InterfaceC1596500rXR
            public final void LIZIZ(SpannableString updated) {
                Intrinsics.checkNotNullParameter(updated, "updated");
                callBack.LIZJ(updated, new C1596560rXX());
            }
        };
        if (!(!c1596420rXJLIZ.LIZIZ.isEmpty())) {
            return;
        }
        C1596240rX1 c1596240rX1 = new C1596240rX1(c1596420rXJLIZ, interfaceC1596500rXR, rendConfig);
        C07SB c07sb = LJ;
        List<C1596330rXA> asyncInfo = c1596420rXJLIZ.LIZIZ;
        c07sb.getClass();
        Intrinsics.checkNotNullParameter(asyncInfo, "asyncInfo");
        new C1596260rX3(asyncInfo).LIZ(c1596240rX1);
    }
}
