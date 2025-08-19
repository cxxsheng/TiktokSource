package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0AIL;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.Text__ProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ListUserEventInfo extends FlexModelBase<IListUserEventInfo> implements IListUserEventInfo, InterfaceC2508409lX, C07WH {
    public static final C0AIL Companion = new C0AIL();
    public static final InterfaceC21248117ym<ListUserEventInfo> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_event_info_type;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public Text content;
    public NullableCachedModelProperty<Text> contentDelegate;

    @SerializedName("event_info_type")
    public int eventInfoType;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListUserEventInfo
    public Text getContent() {
        return this.contentDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListUserEventInfo
    public int getEventInfoType() {
        return ((Integer) getDataNode().get(meta_event_info_type, 0)).intValue();
    }

    public void setContent(Text text) {
        this.contentDelegate.setValue(text);
    }

    public void setEventInfoType(int i) {
        getDataNode().set(meta_event_info_type, Integer.valueOf(i));
    }

    public static final Type meta_content$_anonymous_() {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public ListUserEventInfo() {
        super(IListUserEventInfo.class);
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_content, null);
    }

    public final String exposeName() {
        int eventInfoType = getEventInfoType();
        if (eventInfoType != 5) {
            if (eventInfoType != 6) {
                return "";
            }
            return "order";
        }
        return "browse";
    }

    public final boolean isEcom() {
        if (getEventInfoType() != 5 && getEventInfoType() != 6) {
            return false;
        }
        return true;
    }

    public final boolean needPlaceHolder() {
        if (getEventInfoType() != 2 && getEventInfoType() != 4) {
            return true;
        }
        return false;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("event_info_type", 1, C260330A2a.LIZJ, null);
        meta_event_info_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(72));
        meta_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ListUserEventInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUserEventInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ListUserEventInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListUserEventInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_content, null);
        getDataNode().initWith(reader, META);
    }

    public final Spannable wrapperText(Spannable eventInfo, String placeholder) {
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        if (needPlaceHolder() && placeholder.length() != 0) {
            if (eventInfo.length() == 0) {
                return new SpannableString(placeholder);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (isEcom()) {
                spannableStringBuilder.append((CharSequence) eventInfo);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" | ");
                sb.append(placeholder);
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                return spannableStringBuilder;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(placeholder);
            sb2.append(" | ");
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            spannableStringBuilder.append((CharSequence) eventInfo);
            return spannableStringBuilder;
        }
        return eventInfo;
    }
}
