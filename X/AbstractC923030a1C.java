package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.ReplacementSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0a1C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC923030a1C extends FrameLayout {
    public final int a;
    public PreviewExtendArea b;
    public Room c;
    public Aweme d;
    public String e;
    public boolean f;

    public abstract boolean LIZIZ(PreviewExtendArea previewExtendArea);

    public void LJ() {
        this.f = true;
    }

    public void LJFF() {
    }

    public abstract void LJIIIIZZ();

    public abstract String getTagString();

    public abstract void setClick(PreviewExtendArea previewExtendArea);

    public PreviewExtendArea getData() {
        return this.b;
    }

    public final Aweme getMAweme() {
        return this.d;
    }

    public final String getMEnterFromMerge() {
        return this.e;
    }

    public final PreviewExtendArea getMExtendData() {
        return this.b;
    }

    public final Room getMRoom() {
        return this.c;
    }

    public final int getRes() {
        return this.a;
    }

    public final void setMAweme(Aweme aweme) {
        this.d = aweme;
    }

    public final void setMExtendData(PreviewExtendArea previewExtendArea) {
        this.b = previewExtendArea;
    }

    public final void setMRoom(Room room) {
        this.c = room;
    }

    public final void setNotShow(boolean z) {
        this.f = z;
    }

    public final void setMEnterFromMerge(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public static String LIZLLL(List list) {
        String strRelease = "";
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Part part = (Part) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(part.getText());
                strRelease = StringBuilderCache.release(sb);
            }
        }
        return strRelease;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.AbsExtendAreaView", "com_ss_android_ugc_aweme_feed_widget_extendarea_AbsExtendAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC923030a1C(Context context, int i, int i2) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.e = "";
        this.f = true;
    }

    public void LIZ(PreviewExtendArea previewExtendArea, Aweme aweme, String str) {
        Room room;
        IRoom liveRoom;
        LJIIIIZZ();
        this.f = true;
        this.d = aweme;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            room = AwemeUtilsKt.toRoom(liveRoom);
        } else {
            room = null;
        }
        this.c = room;
        this.b = previewExtendArea;
        if (str == null) {
            str = "";
        }
        this.e = str;
        setClick(previewExtendArea);
    }

    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final SpannableStringBuilder LIZJ(List parts, AppCompatTextView appCompatTextView, boolean z, int i) {
        ?? r3;
        final SpannableString spannableString;
        float fIntValue;
        boolean z2;
        AbsoluteSizeSpan absoluteSizeSpan;
        int i2;
        SpannableString spannableString2;
        List<String> list;
        float fIntValue2;
        Intrinsics.checkNotNullParameter(parts, "parts");
        final Context context = getContext();
        if (context == null || parts.isEmpty()) {
            return null;
        }
        final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = parts.iterator();
        while (it.hasNext()) {
            Part part = (Part) it.next();
            Intrinsics.checkNotNullParameter(part, "part");
            ImageModel image = part.getImage();
            if (image != null && (list = image.mUrls) != null && (!list.isEmpty())) {
                spannableString = new SpannableString(" ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(0, true), 0, 1, 33);
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                Integer fontSize = part.getFontSize();
                if (fontSize != null) {
                    fIntValue2 = fontSize.intValue();
                } else {
                    fIntValue2 = 15.0f;
                }
                floatRef.element = fIntValue2;
                if (fIntValue2 <= 0.0f) {
                    floatRef.element = 15.0f;
                }
                final int length = spannableStringBuilder.length();
                final WeakReference weakReference = new WeakReference(appCompatTextView);
                Lighten.load(new BaseImageUrlModel(list)).loadBitmap(new DummyImageLoadListener() { // from class: X.0aIt
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        float f;
                        int i3;
                        int i4;
                        if (bitmap != null) {
                            SpannableString spannableString3 = spannableString;
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                            int iSp2px = (int) UIUtils.sp2px(context, floatRef.element);
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            if (iSp2px > 0) {
                                f = height / iSp2px;
                            } else {
                                f = 1.0f;
                            }
                            int iLIZIZ = C922990a18.LIZIZ(1);
                            if (width > 0 && f != 0.0f) {
                                i3 = (int) (width / f);
                            } else {
                                i3 = 0;
                            }
                            if (height > 0 && f != 0.0f) {
                                i4 = (int) (height / f);
                            } else {
                                i4 = 0;
                            }
                            bitmapDrawable.setBounds(new Rect(0, iLIZIZ, i3, i4 + C922990a18.LIZIZ(1)));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new ImageSpan(bitmapDrawable, 2), 0, 1, 18);
                            SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                            int i5 = length;
                            spannableStringBuilder2.replace(i5, i5 + 1, (CharSequence) spannableString);
                            TextView textView = weakReference.get();
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                            }
                        }
                    }
                });
                r3 = 1;
            } else {
                String text = part.getText();
                if (text != null && text.length() > 0) {
                    spannableString = new SpannableString(text);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C922990a18.LIZJ(context, part)), 0, text.length(), 17);
                    Integer fontSize2 = part.getFontSize();
                    if (fontSize2 != null) {
                        fIntValue = fontSize2.intValue();
                        if (fIntValue <= 0.0f) {
                            fIntValue = 15.0f;
                        }
                    } else {
                        fIntValue = 15.0f;
                    }
                    if (z && i != 0) {
                        z2 = true;
                        absoluteSizeSpan = new AbsoluteSizeSpan(i, true);
                        i2 = 0;
                    } else {
                        z2 = true;
                        int iSp2px = (int) UIUtils.sp2px(context, fIntValue);
                        i2 = 0;
                        absoluteSizeSpan = new AbsoluteSizeSpan(iSp2px, false);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, absoluteSizeSpan, i2, text.length(), 33);
                    if (Intrinsics.areEqual(part.getBold(), Boolean.TRUE)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(z2 ? 1 : 0), i2, text.length(), 17);
                    }
                    r3 = z2;
                    if (part.getDeleted()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StrikethroughSpan(), i2, text.length(), 33);
                        r3 = z2;
                    }
                } else {
                    r3 = 1;
                    spannableString = new SpannableString("");
                }
            }
            spannableStringBuilder.append((CharSequence) spannableString);
            Integer interval = part.getInterval();
            if (interval != null && interval.intValue() > 0) {
                int iIntValue = interval.intValue();
                spannableString2 = new SpannableString(" ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new AbsoluteSizeSpan(0, r3), 0, r3, 33);
                final float fLIZIZ = C922990a18.LIZIZ(r3);
                final int iLIZIZ = C922990a18.LIZIZ(iIntValue);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ReplacementSpan(fLIZIZ, iLIZIZ) { // from class: X.048e
                    public final float b;
                    public final int c;
                    public final int a = 0;
                    public final int d = 0;

                    {
                        this.b = fLIZIZ;
                        this.c = iLIZIZ;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                        CharSequence charSequenceSubSequence;
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        if (charSequence != null) {
                            charSequenceSubSequence = charSequence.subSequence(i3, i4);
                        } else {
                            charSequenceSubSequence = null;
                        }
                        return (int) (this.c + paint.measureText(String.valueOf(charSequenceSubSequence)));
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence text2, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(text2, "text");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        paint.setColor(this.a);
                        paint.setTextSize(this.b);
                        canvas.drawText(text2, i3, i4, f + this.c, i6 - this.d, paint);
                    }
                }, 0, r3, 33);
            } else {
                spannableString2 = new SpannableString("");
            }
            spannableStringBuilder.append((CharSequence) spannableString2);
        }
        return spannableStringBuilder;
    }

    public final void LJI(DmtTextView dmtTextView, DmtTextView dmtTextView2, DmtTextView dmtTextView3, List parts, boolean z, int i) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Iterator it = parts.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((Part) it.next()).getCuttable()) {
                if (i2 >= 0) {
                    if (i2 == 0) {
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(LIZJ(CollectionsKt__CollectionsJVMKt.listOf(parts.get(i2)), dmtTextView2, z, i));
                        }
                        if (dmtTextView3 != null) {
                            dmtTextView3.setText(LIZJ(CollectionsKt___CollectionsKt.drop(parts, 1), dmtTextView3, z, i));
                            return;
                        }
                        return;
                    }
                    if (dmtTextView != null) {
                        dmtTextView.setText(LIZJ(CollectionsKt___CollectionsKt.slice(parts, RangesKt___RangesKt.until(0, i2)), dmtTextView, z, i));
                    }
                    if (dmtTextView2 != null) {
                        dmtTextView2.setText(LIZJ(CollectionsKt__CollectionsJVMKt.listOf(parts.get(i2)), dmtTextView2, z, i));
                    }
                    if (dmtTextView3 == null) {
                        return;
                    }
                    dmtTextView3.setText(LIZJ(CollectionsKt___CollectionsKt.drop(parts, i2 + 1), dmtTextView3, z, i));
                    return;
                }
            } else {
                i2++;
            }
        }
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setText(LIZJ(parts, dmtTextView3, z, i));
    }
}
