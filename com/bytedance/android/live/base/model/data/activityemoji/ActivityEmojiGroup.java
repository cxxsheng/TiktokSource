package com.bytedance.android.live.base.model.data.activityemoji;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2589909yg;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ActivityEmojiGroup implements InterfaceC2508409lX {
    public static final C2589909yg Companion = new C2589909yg();
    public static final InterfaceC21248117ym<ActivityEmojiGroup> META;
    public static final InterfaceC21252217zR meta_desc;
    public static final InterfaceC21252217zR meta_emoji_list;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_insert_emoji_num;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_tag_icon;

    @SerializedName("emoji_list")
    public List<IActivityEmoji> _activityEmojiList;

    @SerializedName("desc")
    public String _desc;

    @SerializedName("id")
    public long _id;

    @SerializedName("id_str")
    public String _idStr;

    @SerializedName("insert_emoji_num")
    public long _insertEmojiNum;

    @SerializedName("name")
    public String _name;

    @SerializedName("tag_icon")
    public IImageModel _tagIcon;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActivityEmojiGroup(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._activityEmojiList == null) {
            this._activityEmojiList = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final List<IActivityEmoji> getActivityEmojiList() {
        return this._activityEmojiList;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getDesc() {
        return this._desc;
    }

    public final long getId() {
        return this._id;
    }

    public final String getIdStr() {
        return this._idStr;
    }

    public final long getInsertEmojiNum() {
        return this._insertEmojiNum;
    }

    public final String getName() {
        return this._name;
    }

    public final IImageModel getTagIcon() {
        return this._tagIcon;
    }

    public final List<IActivityEmoji> get_activityEmojiList() {
        return this._activityEmojiList;
    }

    public final String get_desc() {
        return this._desc;
    }

    public final long get_id() {
        return this._id;
    }

    public final String get_idStr() {
        return this._idStr;
    }

    public final long get_insertEmojiNum() {
        return this._insertEmojiNum;
    }

    public final String get_name() {
        return this._name;
    }

    public final IImageModel get_tagIcon() {
        return this._tagIcon;
    }

    public final void setActivityEmojiList(List<IActivityEmoji> list) {
        this._activityEmojiList = list;
    }

    public final void setDesc(String str) {
        this._desc = str;
    }

    public final void setId(long j) {
        this._id = j;
    }

    public final void setIdStr(String str) {
        this._idStr = str;
    }

    public final void setInsertEmojiNum(long j) {
        this._insertEmojiNum = j;
    }

    public final void setName(String str) {
        this._name = str;
    }

    public final void setTagIcon(IImageModel iImageModel) {
        this._tagIcon = iImageModel;
    }

    public final void set_activityEmojiList(List<IActivityEmoji> list) {
        this._activityEmojiList = list;
    }

    public final void set_desc(String str) {
        this._desc = str;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public final void set_idStr(String str) {
        this._idStr = str;
    }

    public final void set_insertEmojiNum(long j) {
        this._insertEmojiNum = j;
    }

    public final void set_name(String str) {
        this._name = str;
    }

    public final void set_tagIcon(IImageModel iImageModel) {
        this._tagIcon = iImageModel;
    }

    public ActivityEmojiGroup() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("id_str", 2, c260390A2g, null);
        meta_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("name", 3, c260390A2g, null);
        meta_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tag_icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(186));
        meta_tag_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("desc", 5, c260390A2g, null);
        meta_desc = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("emoji_list", 6, new C1607280rop(new C21247617yh("webcast.data.ActivityEmoji")), AFLambdaS301S0000000_5.get$arr$(185));
        meta_emoji_list = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("insert_emoji_num", 7, c0a2z, null);
        meta_insert_emoji_num = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk2, c21247917yk3, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ActivityEmojiGroup.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ActivityEmojiGroup");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(ActivityEmojiGroup.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
