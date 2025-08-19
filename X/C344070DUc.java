package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0DUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344070DUc {
    public static final /* synthetic */ int LIZ = 0;

    public static GradientDrawable LIZ(Context context, String str) {
        List listSplit$default;
        int size;
        GradientDrawable.Orientation orientation;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        if (listSplit$default != null && (size = listSplit$default.size()) != 0) {
            int i = 0;
            if (size != 1) {
                try {
                    int i2 = Integer.parseInt((String) listSplit$default.get(0));
                    int[] iArr = new int[listSplit$default.size() - 1];
                    for (Object obj : CollectionsKt___CollectionsKt.drop(listSplit$default, 1)) {
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        iArr[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) obj);
                        i = i3;
                    }
                    if (i2 != -135) {
                        if (i2 != -90) {
                            if (i2 != -45) {
                                if (i2 != 0) {
                                    if (i2 != 45) {
                                        if (i2 != 90) {
                                            if (i2 == 135 || i2 != 180) {
                                                orientation = GradientDrawable.Orientation.TL_BR;
                                            } else {
                                                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            }
                                        } else {
                                            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                                        }
                                    } else {
                                        orientation = GradientDrawable.Orientation.BL_TR;
                                    }
                                } else {
                                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                                }
                            } else {
                                orientation = GradientDrawable.Orientation.BR_TL;
                            }
                        } else {
                            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                        }
                    } else {
                        orientation = GradientDrawable.Orientation.TR_BL;
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
                    gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 2.0f));
                    return gradientDrawable;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.tag7", "gbacgro", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get background string transcode error with string ");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                }
            } else {
                try {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) listSplit$default.get(0)));
                    gradientDrawable2.setCornerRadius(UIUtils.dip2Px(context, 4.0f));
                    return gradientDrawable2;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.tag7", "gbacgro", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get background string transcode error with string ");
                    sb2.append(str);
                    StringBuilderCache.release(sb2);
                    return null;
                }
            }
        }
        return null;
    }
}
