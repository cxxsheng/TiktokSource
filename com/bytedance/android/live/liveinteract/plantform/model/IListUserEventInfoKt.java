package com.bytedance.android.live.liveinteract.plantform.model;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IListUserEventInfoKt {
    public static final String exposeName(IListUserEventInfo iListUserEventInfo) {
        Intrinsics.checkNotNullParameter(iListUserEventInfo, "<this>");
        int eventInfoType = iListUserEventInfo.getEventInfoType();
        if (eventInfoType != 5) {
            if (eventInfoType != 6) {
                return "";
            }
            return "order";
        }
        return "browse";
    }

    public static final Spannable wrapperText(IListUserEventInfo iListUserEventInfo, Spannable eventInfo, String placeholder) {
        boolean z;
        Intrinsics.checkNotNullParameter(iListUserEventInfo, "<this>");
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        if (iListUserEventInfo.getEventInfoType() != 2 && iListUserEventInfo.getEventInfoType() != 4 && placeholder.length() != 0) {
            if (eventInfo.length() == 0) {
                return new SpannableString(placeholder);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (iListUserEventInfo.getEventInfoType() != 5 && iListUserEventInfo.getEventInfoType() != 6) {
                z = false;
            } else {
                z = true;
            }
            if (!z && iListUserEventInfo.getEventInfoType() != 8) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(placeholder);
                sb.append(" | ");
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                spannableStringBuilder.append((CharSequence) eventInfo);
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) eventInfo);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" | ");
            sb2.append(placeholder);
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            return spannableStringBuilder;
        }
        return eventInfo;
    }
}
