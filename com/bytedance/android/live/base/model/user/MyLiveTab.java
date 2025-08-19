package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C956080asV;
import X.C956090asW;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class MyLiveTab implements InterfaceC2508409lX {
    public static final C956090asW Companion = new Object() { // from class: X.0asW
    };
    public static final InterfaceC21248117ym<MyLiveTab> META;
    public static final InterfaceC21252217zR meta_biz_name;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_items;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("biz_name")
    public String _bizName;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra _extra;

    @SerializedName("items")
    public List<MyLiveTabItem> _items;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String _title;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyLiveTab(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._items == null) {
            this._items = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getBizName() {
        return this._bizName;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Extra getExtra() {
        return this._extra;
    }

    public final List<MyLiveTabItem> getItems() {
        return this._items;
    }

    public final String getTitle() {
        return this._title;
    }

    public final String get_bizName() {
        return this._bizName;
    }

    public final Extra get_extra() {
        return this._extra;
    }

    public final List<MyLiveTabItem> get_items() {
        return this._items;
    }

    public final String get_title() {
        return this._title;
    }

    public final void setBizName(String str) {
        this._bizName = str;
    }

    public final void setExtra(Extra extra) {
        this._extra = extra;
    }

    public final void setItems(List<MyLiveTabItem> list) {
        this._items = list;
    }

    public final void setTitle(String str) {
        this._title = str;
    }

    public final void set_bizName(String str) {
        this._bizName = str;
    }

    public final void set_extra(Extra extra) {
        this._extra = extra;
    }

    public final void set_items(List<MyLiveTabItem> list) {
        this._items = list;
    }

    public final void set_title(String str) {
        this._title = str;
    }

    public static final class Extra implements InterfaceC2508409lX {
        public static final C956080asV Companion = new Object() { // from class: X.0asV
        };
        public static final InterfaceC21248117ym<Extra> META;
        public static final InterfaceC21252217zR meta_cost;
        public static final InterfaceC21252217zR meta_has_more;
        public static final InterfaceC21252217zR meta_next_query_index;

        @SerializedName("cost")
        public long _cost;

        @SerializedName("has_more")
        public boolean _hasMore;

        @SerializedName("next_query_index")
        public long _nextQueryIndex;
        public transient FlexDataNode dataNode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Extra(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        public final long getCost() {
            return this._cost;
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public final boolean getHasMore() {
            return this._hasMore;
        }

        public final long getNextQueryIndex() {
            return this._nextQueryIndex;
        }

        public final long get_cost() {
            return this._cost;
        }

        public final boolean get_hasMore() {
            return this._hasMore;
        }

        public final long get_nextQueryIndex() {
            return this._nextQueryIndex;
        }

        public final void setCost(long j) {
            this._cost = j;
        }

        public final void setHasMore(boolean z) {
            this._hasMore = z;
        }

        public final void setNextQueryIndex(long j) {
            this._nextQueryIndex = j;
        }

        public final void set_cost(long j) {
            this._cost = j;
        }

        public final void set_hasMore(boolean z) {
            this._hasMore = z;
        }

        public final void set_nextQueryIndex(long j) {
            this._nextQueryIndex = j;
        }

        public Extra() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0asV] */
        static {
            C21247917yk c21247917yk = new C21247917yk("has_more", 1, C260360A2d.LIZJ, null);
            meta_has_more = c21247917yk;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("next_query_index", 2, c0a2z, null);
            meta_next_query_index = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("cost", 3, c0a2z, null);
            meta_cost = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Extra.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MyLiveTab.Extra");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(Extra.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public MyLiveTab() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0asW] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("biz_name", 1, c260390A2g, null);
        meta_biz_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("items", 3, new C1607280rop(new C21247617yh("webcast.data.MyLiveTabItem")), AFLambdaS320S0000000_22.get$arr$(185));
        meta_items = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, new C21247617yh("webcast.data.MyLiveTab.Extra"), AFLambdaS320S0000000_22.get$arr$(184));
        meta_extra = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MyLiveTab.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MyLiveTab");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(MyLiveTab.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
