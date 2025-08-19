package com.bytedance.android.live.broadcast.api.model;

import X.C04PW;
import X.C04WJ;
import X.C0A2Z;
import X.C0A70;
import X.C0A9W;
import X.C0ACJ;
import X.C1445510nbu;
import X.C1463540o4z;
import X.C1463550o50;
import X.C1463560o51;
import X.C1463580o53;
import X.C1463590o54;
import X.C1463680o5D;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2436309Zu;
import X.C2458809dX;
import X.C2473909fy;
import X.C2491509io;
import X.C2491709iq;
import X.C2537709qG;
import X.C2537909qI;
import X.C2538209qL;
import X.C2585009xt;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C261070A4w;
import X.InterfaceC1442890nXg;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.model.component.BottomToolBarComponent;
import com.bytedance.android.live.broadcast.api.model.component.CategoryComponent;
import com.bytedance.android.live.broadcast.api.model.component.ComponentConfig;
import com.bytedance.android.live.broadcast.api.model.component.CreateButtonComponent;
import com.bytedance.android.live.broadcast.api.model.component.CreateModeComponent;
import com.bytedance.android.live.broadcast.api.model.component.CustomerServiceComponent;
import com.bytedance.android.live.broadcast.api.model.component.LiveTopicComponent;
import com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.CreateInfoResponse.CreateInfo")
/* loaded from: classes25.dex */
public final class RoomCreateInfo implements InterfaceC1442890nXg, InterfaceC2508409lX {
    public static final C21247717yi G2;

    @SerializedName("local_ads_schema")
    public String A;

    @SerializedName("local_ads_user_tag")
    public Boolean B;

    @SerializedName("new_anchor_flag")
    public int C;

    @SerializedName("fans_club_config")
    public C2585009xt C1;

    @SerializedName("live_topic_component")
    public LiveTopicComponent C2;

    @SerializedName("is_media")
    public boolean D;

    @SerializedName("is_gov")
    public boolean E;

    @SerializedName("category_node")
    public List<CategoryNode> F;

    @SerializedName("obs_audit_status")
    public C1445510nbu G;

    @SerializedName("activity")
    public ActivityBanner H;

    @SerializedName("urge_count")
    public long H0;

    @SerializedName("create_page_config")
    public CreatePageConfig H1;

    @SerializedName("block_info")
    public List<BlockDetail> I;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("live_guide_intercept_strategy")
    public int f5570J;

    @SerializedName("bubble_info")
    public Map<String, ItemBubbleInfo> K;

    @SerializedName("is_not_block_create_global")
    public boolean L;

    @SerializedName("rank_anchor_hour")
    public long L0;

    @SerializedName("anchor_monitor_info")
    public C2537909qI L1;

    @SerializedName("user_verified_type")
    public String M;

    @SerializedName("audience_display_type")
    public int N;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("commodity_no_filter")
    public int f5571O;

    @SerializedName("is_commodity_no_filter_default_open")
    public boolean P;

    @SerializedName("preview_stream")
    public C1463560o51 P0;

    @IgnoreProtoFieldCheck
    @SerializedName("activity_declaration")
    public C2473909fy P1;

    @SerializedName("visibility_range")
    public int Q;

    @IgnoreProtoFieldCheck
    @SerializedName("first_message_id")
    public String R;

    @SerializedName("public_area_config")
    public C2538209qL S;

    @SerializedName("anchor_info")
    public C2537709qG T;

    @SerializedName("room_intro_info")
    public RoomIntroInfo T1;

    @SerializedName("audience_linkmic_info")
    public C0A70 U;

    @SerializedName("disable_info")
    public C261070A4w V;

    @SerializedName("book_count")
    public long V0;
    public final transient ReflectiveFlexDataNode V1;

    @SerializedName("config_info")
    public C1463580o53 W;

    /* renamed from: X, reason: collision with root package name */
    @IgnoreProtoFieldCheck
    @SerializedName("custom_push_stream_info")
    public Map<Long, PushStreamInfo> f5572X;

    /* renamed from: Y, reason: collision with root package name */
    @SerializedName("replay_setting")
    public C1463590o54 f5573Y;

    @SerializedName("dou_coin_count")
    public long Z;

    @SerializedName("setting_prompt")
    public C2458809dX a;

    @SerializedName("cover")
    public ImageModel b;

    @SerializedName("is_vip")
    public boolean b1;

    @SerializedName("component_config")
    public Map<Integer, ComponentConfig> b2;

    @SerializedName("cover_audit_status")
    public long c;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String d;

    @SerializedName("go_live_prompt")
    public String e;

    @SerializedName("live_scenario")
    public C1463680o5D f;

    @SerializedName("never_go_live_flag")
    public int g;

    @SerializedName("starInfo")
    public C0A9W g1;

    @SerializedName("top_area_component")
    public TopAreaComponent g2;

    @SerializedName("anchor_prompt_type")
    public int h;

    @SerializedName("block_prompt")
    public String i;

    @SerializedName("block_schema_locale")
    public String j;

    @SerializedName("block_schema")
    public String k;

    @SerializedName("is_show_user_card")
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("un_block_time")
    public long f5574m;

    @SerializedName("auto_un_block_prompts")
    public String n;

    @SerializedName("block_status")
    public int o;

    @SerializedName("auto_cover")
    public long p;
    public Long p1;

    @SerializedName("customer_service_component")
    public CustomerServiceComponent p2;

    @SerializedName("anchor_fans_info")
    public AnchorFansInfo q;

    @SerializedName("push_stream_info_map")
    public Map<Long, PushStreamInfo> r;

    @SerializedName("anchor_info_bar_data")
    public AnchorInfoBarData s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("pc_live_permission_apply")
    public boolean f5575t;

    @SerializedName("auto_close_interval_list")
    public List<Long> u;

    @SerializedName("paid_live_info")
    public C1463540o4z u1;

    @SerializedName("create_button_component")
    public CreateButtonComponent u2;

    @SerializedName("auto_close_interval")
    public Long v;

    @SerializedName("pc_live_permission_apply_status")
    public int v1;

    @SerializedName("create_mode_component")
    public CreateModeComponent v2;

    @SerializedName("default_sync_to_xt")
    public boolean w;

    @SerializedName("linkmic_setting")
    public List<C2491709iq> x;

    @SerializedName("pc_live_permission_apply_button_text")
    public String x1;

    @SerializedName("bottom_toolbar_component")
    public BottomToolBarComponent x2;

    @SerializedName("linkmic_scene_has_ever_open")
    public List<Integer> y;

    @SerializedName("desire_info")
    public C2491509io y1;

    @SerializedName("category_component")
    public CategoryComponent y2;

    @SerializedName("circle_info")
    public C2436309Zu z;

    @Override // X.InterfaceC1442890nXg
    public final LiveTopicComponent LIZ() {
        return this.C2;
    }

    @Override // X.InterfaceC1442890nXg
    public final CustomerServiceComponent LIZIZ() {
        return this.p2;
    }

    @Override // X.InterfaceC1442890nXg
    public final CategoryComponent LIZJ() {
        return this.y2;
    }

    @Override // X.InterfaceC1442890nXg
    public final CreateButtonComponent LIZLLL() {
        return this.u2;
    }

    @Override // X.InterfaceC1442890nXg
    public final CreateModeComponent LJ() {
        return this.v2;
    }

    @Override // X.InterfaceC1442890nXg
    public final TopAreaComponent LJFF() {
        return this.g2;
    }

    @Override // X.InterfaceC1442890nXg
    public final Map<Integer, ComponentConfig> getComponentConfig() {
        return this.b2;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.V1;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LiveTabEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LiveTabEnum[] $VALUES;
        public static final LiveTabEnum AudioTab;
        public static final LiveTabEnum LiveAll;
        public static final LiveTabEnum MediaTab;
        public static final LiveTabEnum NopeTab;
        public static final LiveTabEnum NormalTab;
        public static final LiveTabEnum ScreenShotTab;
        public static final LiveTabEnum ThirdPartyTab;
        public final int value;

        public static EnumEntries<LiveTabEnum> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LiveTabEnum[] values() {
            return (LiveTabEnum[]) $VALUES.clone();
        }

        static {
            LiveTabEnum liveTabEnum = new LiveTabEnum("NopeTab", 0, 0);
            NopeTab = liveTabEnum;
            LiveTabEnum liveTabEnum2 = new LiveTabEnum("NormalTab", 1, 1);
            NormalTab = liveTabEnum2;
            LiveTabEnum liveTabEnum3 = new LiveTabEnum("MediaTab", 2, 1);
            MediaTab = liveTabEnum3;
            LiveTabEnum liveTabEnum4 = new LiveTabEnum("AudioTab", 3, 2);
            AudioTab = liveTabEnum4;
            LiveTabEnum liveTabEnum5 = new LiveTabEnum("ScreenShotTab", 4, 3);
            ScreenShotTab = liveTabEnum5;
            LiveTabEnum liveTabEnum6 = new LiveTabEnum("ThirdPartyTab", 5, 4);
            ThirdPartyTab = liveTabEnum6;
            LiveTabEnum liveTabEnum7 = new LiveTabEnum("LiveAll", 6, 999);
            LiveAll = liveTabEnum7;
            LiveTabEnum[] liveTabEnumArr = {liveTabEnum, liveTabEnum2, liveTabEnum3, liveTabEnum4, liveTabEnum5, liveTabEnum6, liveTabEnum7};
            $VALUES = liveTabEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(liveTabEnumArr);
        }

        public static LiveTabEnum valueOf(String str) {
            return (LiveTabEnum) Enum.valueOf(LiveTabEnum.class, str);
        }

        public LiveTabEnum(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @ProtoMessage("webcast.api.room.CreateInfoResponse.Activity")
    public static final class ActivityBanner implements InterfaceC2508409lX {
        public static final C21247717yi g;

        @SerializedName("icon_url")
        public String a;

        @SerializedName("icon_schema_url")
        public String b;

        @SerializedName("banner")
        public Map<Long, C1463550o50> c;

        @SerializedName("tabsToBanners")
        public Map<Long, BannerList> d;
        public final transient ReflectiveFlexDataNode e;

        @SerializedName("bubble")
        public String f;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ActivityBanner(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.e = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, g);
            if (this.c == null) {
                this.c = new LinkedHashMap();
            }
            if (this.d == null) {
                this.d = new LinkedHashMap();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.e;
        }

        public ActivityBanner() {
            this.e = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("icon_url", 25, c260390A2g, null);
            C21247917yk c21247917yk2 = new C21247917yk("icon_schema_url", 26, c260390A2g, null);
            C0A2Z c0a2z = C0A2Z.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("bubble", 28, c260390A2g, null), c21247917yk2, new C21247917yk("banner", 27, new C1607300ror(c0a2z, new C21247617yh("webcast.api.room.CreateInfoResponse.Banner")), AFLambdaS328S0000000_30.get$arr$(39)), new C21247917yk("tabsToBanners", 29, new C1607300ror(c0a2z, new C21247617yh("webcast.api.room.CreateInfoResponse.BannerList")), AFLambdaS328S0000000_30.get$arr$(40))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ActivityBanner.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.Activity");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            g = new C21247717yi(ActivityBanner.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        public final C1463550o50 LIZ(LiveMode liveMode) {
            int value = -1;
            if (liveMode != null) {
                int i = C04PW.LIZ[liveMode.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                value = LiveTabEnum.ThirdPartyTab.getValue();
                            }
                        } else {
                            value = LiveTabEnum.ScreenShotTab.getValue();
                        }
                    } else {
                        value = LiveTabEnum.AudioTab.getValue();
                    }
                } else {
                    value = LiveTabEnum.NormalTab.getValue();
                }
            }
            Map<Long, C1463550o50> map = this.c;
            if (map != null) {
                return map.get(Long.valueOf(value));
            }
            return null;
        }

        public final List<C1463550o50> LIZIZ(LiveMode liveMode) {
            BannerList bannerList;
            int value = -1;
            if (liveMode != null) {
                int i = C04PW.LIZ[liveMode.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                value = LiveTabEnum.ThirdPartyTab.getValue();
                            }
                        } else {
                            value = LiveTabEnum.ScreenShotTab.getValue();
                        }
                    } else {
                        value = LiveTabEnum.AudioTab.getValue();
                    }
                } else {
                    value = LiveTabEnum.NormalTab.getValue();
                }
            }
            Map<Long, BannerList> map = this.d;
            if (map != null && (bannerList = map.get(Long.valueOf(value))) != null) {
                return bannerList.a;
            }
            return null;
        }
    }

    @ProtoMessage("webcast.api.room.AnchorInfoBarData")
    /* loaded from: classes51.dex */
    public static final class AnchorInfoBarData implements InterfaceC2508409lX {
        public static final C21247717yi f;

        @SerializedName("icon")
        public ImageModel a;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String b;

        @SerializedName("jump_text")
        public String c;

        @SerializedName("url")
        public String d;
        public final transient ReflectiveFlexDataNode e;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnchorInfoBarData(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.e = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, f);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.e;
        }

        public AnchorInfoBarData() {
            this.e = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(392));
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
            C21247917yk c21247917yk3 = new C21247917yk("jump_text", 3, c260390A2g, null);
            C21247917yk c21247917yk4 = new C21247917yk("url", 4, c260390A2g, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorInfoBarData.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.AnchorInfoBarData");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            f = new C21247717yi(AnchorInfoBarData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.api.room.CreateInfoResponse.CreatePageConfig")
    public static final class CreatePageConfig implements InterfaceC2508409lX {
        public static final C21247717yi e;

        @SerializedName("config_map")
        public Map<String, TabConfig> a;

        @SerializedName("platform_config_map")
        public Map<String, TabConfig> b;

        @SerializedName("old_toolbar_configs")
        public List<String> c;
        public final transient ReflectiveFlexDataNode d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CreatePageConfig(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.d = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, e);
            if (this.a == null) {
                this.a = new LinkedHashMap();
            }
            if (this.b == null) {
                this.b = new LinkedHashMap();
            }
            if (this.c == null) {
                this.c = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.d;
        }

        public CreatePageConfig() {
            this.d = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("config_map", 1, new C1607300ror(c260390A2g, new C21247617yh("webcast.api.room.CreateInfoResponse.TabConfig")), AFLambdaS328S0000000_30.get$arr$(64));
            C21247917yk c21247917yk2 = new C21247917yk("platform_config_map", 2, new C1607300ror(c260390A2g, new C21247617yh("webcast.api.room.CreateInfoResponse.TabConfig")), AFLambdaS328S0000000_30.get$arr$(65));
            C21247917yk c21247917yk3 = new C21247917yk("old_toolbar_configs", 99, new C1607280rop(c260390A2g), null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CreatePageConfig.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.CreatePageConfig");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(CreatePageConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.api.room.CreateInfoResponse.GroupConfig")
    public static final class GroupConfig implements InterfaceC2508409lX {
        public static final C21247717yi d;

        @SerializedName("group_name")
        public String a;

        @SerializedName("config_items")
        public List<ConfigItem> b;
        public final transient ReflectiveFlexDataNode c;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.c;
        }

        public GroupConfig() {
            this.a = "";
            this.c = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("group_name", 1, C260390A2g.LIZJ, null), new C21247917yk("config_items", 2, new C1607280rop(new C21247617yh("webcast.api.room.CreateInfoResponse.ConfigItem")), AFLambdaS328S0000000_30.get$arr$(66))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupConfig.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.GroupConfig");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            d = new C21247717yi(GroupConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public GroupConfig(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.a = "";
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.c = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, d);
            if (this.b == null) {
                this.b = new ArrayList();
            }
        }
    }

    @ProtoMessage("webcast.api.room.CreateInfoResponse.TabConfig")
    public static final class TabConfig implements InterfaceC2508409lX {
        public static final C21247717yi d;

        @SerializedName("normal_items")
        public List<ConfigItem> a;

        @SerializedName("more_items")
        public List<GroupConfig> b;
        public final transient ReflectiveFlexDataNode c;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TabConfig(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.c = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, d);
            if (this.a == null) {
                this.a = new ArrayList();
            }
            if (this.b == null) {
                this.b = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.c;
        }

        public TabConfig() {
            this.c = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("more_items", 2, new C1607280rop(new C21247617yh("webcast.api.room.CreateInfoResponse.GroupConfig")), AFLambdaS328S0000000_30.get$arr$(67)), new C21247917yk("normal_items", 1, new C1607280rop(new C21247617yh("webcast.api.room.CreateInfoResponse.ConfigItem")), AFLambdaS328S0000000_30.get$arr$(68))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TabConfig.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.TabConfig");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            d = new C21247717yi(TabConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.api.room.AnchorFansInfo")
    /* loaded from: classes51.dex */
    public static final class AnchorFansInfo implements InterfaceC2508409lX {
        public static final C21247717yi g;

        @SerializedName("online_fans_count")
        public int a;

        @SerializedName("online_friend_count")
        public int b;

        @SerializedName("living_friend_count")
        public int c;

        @SerializedName("avatar_type")
        public int d;

        @SerializedName("avatars")
        public List<ImageModel> e;
        public final transient ReflectiveFlexDataNode f;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.f;
        }

        public AnchorFansInfo() {
            this.e = new ArrayList();
            this.f = new ReflectiveFlexDataNode(this);
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("living_friend_count", 3, c0a2z, null), new C21247917yk("online_fans_count", 1, c0a2z, null), new C21247917yk("online_friend_count", 2, c0a2z, null), new C21247917yk("avatar_type", 4, c0a2z, null), new C21247917yk("avatars", 5, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(391))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorFansInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.AnchorFansInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            g = new C21247717yi(AnchorFansInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnchorFansInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.e = new ArrayList();
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.f = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, g);
        }
    }

    @ProtoMessage("webcast.api.room.CreateInfoResponse.BannerList")
    public static final class BannerList implements InterfaceC2508409lX {
        public static final C21247717yi c;

        @SerializedName("banners")
        public List<C1463550o50> a;
        public final transient ReflectiveFlexDataNode b;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.b;
        }

        public BannerList() {
            this.a = new ArrayList();
            this.b = new ReflectiveFlexDataNode(this);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("banners", 1, new C1607280rop(new C21247617yh("webcast.api.room.CreateInfoResponse.Banner")), AFLambdaS328S0000000_30.get$arr$(41))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BannerList.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.BannerList");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(BannerList.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BannerList(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.a = new ArrayList();
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.b = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, c);
            if (this.a == null) {
                this.a = new ArrayList();
            }
        }
    }

    @ProtoMessage("webcast.api.room.BlockDetail")
    public static final class BlockDetail implements InterfaceC2508409lX {
        public static final C21247717yi o;

        @SerializedName("live_tab")
        public int a;

        @SerializedName("block_status")
        public int b;

        @SerializedName("block_prompt")
        public String c;

        @SerializedName("un_block_time")
        public long d;

        @SerializedName("block_schema_locale")
        public String e;

        @SerializedName("auto_un_block_prompts")
        public String f;

        @SerializedName("is_not_block_create")
        public boolean g;

        @SerializedName("block_schema")
        public String h;

        @SerializedName("button_text")
        public String i;

        @SerializedName("icon")
        public ImageModel j;

        @SerializedName("prompt_type")
        public int k;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public Map<String, String> l;

        /* renamed from: m, reason: collision with root package name */
        public final transient ReflectiveFlexDataNode f5576m;

        @SerializedName("dialog_info")
        public String n;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.f5576m;
        }

        public BlockDetail() {
            this.i = "";
            this.f5576m = new ReflectiveFlexDataNode(this);
            this.n = "";
        }

        static {
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("live_tab", 1, c260330A2a, null);
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("block_status", 2, c0a2z, null);
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("block_prompt", 3, c260390A2g, null);
            C21247917yk c21247917yk4 = new C21247917yk("un_block_time", 4, c0a2z, null);
            C21247917yk c21247917yk5 = new C21247917yk("block_schema_locale", 5, c260390A2g, null);
            C21247917yk c21247917yk6 = new C21247917yk("auto_un_block_prompts", 6, c260390A2g, null);
            C21247917yk c21247917yk7 = new C21247917yk("is_not_block_create", 7, C260360A2d.LIZJ, null);
            C21247917yk c21247917yk8 = new C21247917yk("block_schema", 8, c260390A2g, null);
            C21247917yk c21247917yk9 = new C21247917yk("button_text", 13, c260390A2g, null);
            C21247917yk c21247917yk10 = new C21247917yk("icon", 10, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(75));
            C21247917yk c21247917yk11 = new C21247917yk("prompt_type", 9, c260330A2a, null);
            C21247917yk c21247917yk12 = new C21247917yk(MiPushMessage.KEY_EXTRA, 11, new C1607300ror(c260390A2g, c260390A2g), null);
            C21247917yk c21247917yk13 = new C21247917yk("dialog_info", 12, c260390A2g, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk10, c21247917yk8, c21247917yk7, c21247917yk6, c21247917yk12, c21247917yk11, c21247917yk9};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BlockDetail.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.BlockDetail");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 13);
            o = new C21247717yi(BlockDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BlockDetail(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.i = "";
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.f5576m = reflectiveFlexDataNode;
            this.n = "";
            reflectiveFlexDataNode.initWith(reader, o);
            if (this.l == null) {
                this.l = new LinkedHashMap();
            }
        }
    }

    @ProtoMessage("webcast.api.room.CreateInfoResponse.ConfigItem")
    public static final class ConfigItem implements InterfaceC2508409lX {
        public static final C21247717yi v;

        @SerializedName("name")
        public String a;

        @SerializedName("order")
        public int b;

        @SerializedName("text")
        public String c;

        @SerializedName("icon")
        public ImageModel d;

        @SerializedName("inner_icon")
        public ImageModel e;

        @SerializedName("selected_icon")
        public ImageModel f;

        @SerializedName("schema")
        public String g;

        @SerializedName("excluded_by_other_items")
        public List<String> h;

        @SerializedName("type")
        public int i;

        @SerializedName("button_text")
        public String j;

        @SerializedName("sub_text")
        public String k;

        @SerializedName("switch_status")
        public boolean l;

        /* renamed from: m, reason: collision with root package name */
        @SerializedName("panel_name")
        public String f5577m;

        @SerializedName("sub_items")
        public List<GroupConfig> n;

        @SerializedName("show_in_sub_tabs")
        public List<Integer> o;

        @SerializedName("dot_type")
        @IgnoreProtoDecode
        public int p;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public String q;

        @SerializedName("toolbar_component_type")
        public Integer r;
        public final transient ReflectiveFlexDataNode s;

        /* renamed from: t, reason: collision with root package name */
        @SerializedName("bubble_info")
        public ItemBubbleInfo f5578t;

        @SerializedName("dot_info")
        public ItemDotInfo u;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.s;
        }

        public ConfigItem() {
            this.a = "";
            this.b = -1;
            this.c = "";
            this.g = "";
            this.j = "";
            this.k = "";
            this.f5577m = "";
            this.q = "";
            this.s = new ReflectiveFlexDataNode(this);
        }

        public final int LIZ() {
            CommonDot dot;
            Integer numValueOf;
            ItemDotInfo itemDotInfo = this.u;
            if (itemDotInfo != null && (dot = itemDotInfo.getDot()) != null && (numValueOf = Integer.valueOf(dot.getDisappearMode())) != null) {
                if (numValueOf.intValue() == 0) {
                    return 3;
                }
                if (numValueOf.intValue() == 1) {
                    return 2;
                }
            }
            return this.p;
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("order", 2, c260330A2a, null);
            C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
            C21247917yk c21247917yk4 = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(77));
            C21247917yk c21247917yk5 = new C21247917yk("inner_icon", 12, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(78));
            C21247917yk c21247917yk6 = new C21247917yk("selected_icon", 13, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(79));
            C21247917yk c21247917yk7 = new C21247917yk("schema", 5, c260390A2g, null);
            C21247917yk c21247917yk8 = new C21247917yk("excluded_by_other_items", 6, new C1607280rop(c260390A2g), null);
            C21247917yk c21247917yk9 = new C21247917yk("type", 7, c260330A2a, null);
            C21247917yk c21247917yk10 = new C21247917yk("button_text", 8, c260390A2g, null);
            C21247917yk c21247917yk11 = new C21247917yk("sub_text", 9, c260390A2g, null);
            C21247917yk c21247917yk12 = new C21247917yk("switch_status", 10, C260360A2d.LIZJ, null);
            C21247917yk c21247917yk13 = new C21247917yk("panel_name", 14, c260390A2g, null);
            C21247917yk c21247917yk14 = new C21247917yk("sub_items", 11, new C1607280rop(new C21247617yh("webcast.api.room.CreateInfoResponse.GroupConfig")), AFLambdaS328S0000000_30.get$arr$(63));
            C21247917yk c21247917yk15 = new C21247917yk("show_in_sub_tabs", 15, new C1607280rop(c260330A2a), null);
            C21247917yk c21247917yk16 = new C21247917yk(MiPushMessage.KEY_EXTRA, 17, c260390A2g, null);
            C21247917yk c21247917yk17 = new C21247917yk("toolbar_component_type", 21, c260330A2a, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk11, c21247917yk15, new C21247917yk("dot_info", 20, new C21247617yh("webcast.data.ItemDotInfo"), AFLambdaS328S0000000_30.get$arr$(62)), c21247917yk14, c21247917yk4, new C21247917yk("bubble_info", 19, new C21247617yh("webcast.data.ItemBubbleInfo"), AFLambdaS328S0000000_30.get$arr$(61)), c21247917yk9, c21247917yk12, c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk16, c21247917yk, c21247917yk13, c21247917yk3, c21247917yk10, c21247917yk17, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ConfigItem.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.ConfigItem");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 19);
            v = new C21247717yi(ConfigItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        public final void LIZIZ(int i) {
            this.p = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ConfigItem(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.a = "";
            this.b = -1;
            this.c = "";
            this.g = "";
            this.j = "";
            this.k = "";
            this.f5577m = "";
            this.q = "";
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.s = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, v);
            if (this.h == null) {
                this.h = new ArrayList();
            }
            if (this.n == null) {
                this.n = new ArrayList();
            }
            if (this.o == null) {
                this.o = new ArrayList();
            }
        }
    }

    @ProtoMessage("webcast.api.room.PushStreamInfo")
    /* loaded from: classes51.dex */
    public static final class PushStreamInfo implements InterfaceC2508409lX {
        public static final C21247717yi e;

        @SerializedName("default_resolution_key")
        public String a;

        @SerializedName("recommend_resolution_key")
        public String b;

        @SerializedName("resolutions")
        public List<C0ACJ> c;
        public final transient ReflectiveFlexDataNode d;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.d;
        }

        public PushStreamInfo() {
            this.a = "";
            this.b = "";
            this.c = new ArrayList();
            this.d = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("recommend_resolution_key", 3, c260390A2g, null), new C21247917yk("resolutions", 2, new C1607280rop(new C21247617yh("webcast.api.room.PushStreamInfo.Resolution")), AFLambdaS301S0000000_5.get$arr$(409)), new C21247917yk("default_resolution_key", 1, c260390A2g, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PushStreamInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PushStreamInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(PushStreamInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public PushStreamInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.a = "";
            this.b = "";
            this.c = new ArrayList();
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.d = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, e);
        }
    }

    public RoomCreateInfo() {
        Boolean bool = Boolean.FALSE;
        this.l = bool;
        this.u = new ArrayList();
        this.v = 0L;
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.B = bool;
        this.F = new ArrayList();
        this.I = new ArrayList();
        this.K = new HashMap();
        this.N = 99;
        this.f5571O = 1;
        this.R = "";
        this.V1 = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("setting_prompt", 41, new C21247617yh("webcast.api.room.CreateInfoResponse.SettingPrompt"), AFLambdaS301S0000000_5.get$arr$(407));
        C21247917yk c21247917yk2 = new C21247917yk("cover", 1, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(76));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("cover_audit_status", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("go_live_prompt", 4, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("live_scenario", 6, new C21247617yh("webcast.api.room.LiveSenarioMessage"), AFLambdaS328S0000000_30.get$arr$(54));
        C21247917yk c21247917yk7 = new C21247917yk("never_go_live_flag", 7, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("anchor_prompt_type", 5, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("block_prompt", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("block_schema_locale", 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("block_schema", 53, c260390A2g, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk12 = new C21247917yk("is_show_user_card", 54, c260360A2d, null);
        C21247917yk c21247917yk13 = new C21247917yk("un_block_time", 15, c0a2z, null);
        C21247917yk c21247917yk14 = new C21247917yk("auto_un_block_prompts", 16, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("block_status", 8, c0a2z, null);
        C21247917yk c21247917yk16 = new C21247917yk("auto_cover", 12, c0a2z, null);
        C21247917yk c21247917yk17 = new C21247917yk("anchor_fans_info", 13, new C21247617yh("webcast.api.room.AnchorFansInfo"), AFLambdaS301S0000000_5.get$arr$(394));
        C21247917yk c21247917yk18 = new C21247917yk("push_stream_info_map", 25, new C1607300ror(c0a2z, new C21247617yh("webcast.api.room.PushStreamInfo")), AFLambdaS301S0000000_5.get$arr$(405));
        C21247917yk c21247917yk19 = new C21247917yk("anchor_info_bar_data", 21, new C21247617yh("webcast.api.room.AnchorInfoBarData"), AFLambdaS301S0000000_5.get$arr$(396));
        C21247917yk c21247917yk20 = new C21247917yk("pc_live_permission_apply", 23, c260360A2d, null);
        C21247917yk c21247917yk21 = new C21247917yk("auto_close_interval_list", 28, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk22 = new C21247917yk("auto_close_interval", 29, c0a2z, null);
        C21247917yk c21247917yk23 = new C21247917yk("default_sync_to_xt", 57, c260360A2d, null);
        C21247917yk c21247917yk24 = new C21247917yk("linkmic_setting", 31, new C1607280rop(new C21247617yh("webcast.api.room.CreateInfoResponse.LinkmicSetting")), AFLambdaS301S0000000_5.get$arr$(403));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk25 = new C21247917yk("linkmic_scene_has_ever_open", 32, new C1607280rop(c260330A2a), null);
        C21247917yk c21247917yk26 = new C21247917yk("circle_info", 38, new C21247617yh("webcast.api.room.RoomCreateCircleInfo"), AFLambdaS301S0000000_5.get$arr$(398));
        C21247917yk c21247917yk27 = new C21247917yk("local_ads_schema", 59, c260390A2g, null);
        C21247917yk c21247917yk28 = new C21247917yk("local_ads_user_tag", 108, c260360A2d, null);
        C21247917yk c21247917yk29 = new C21247917yk("new_anchor_flag", 20, c0a2z, null);
        C21247917yk c21247917yk30 = new C21247917yk("is_media", 36, c260360A2d, null);
        C21247917yk c21247917yk31 = new C21247917yk("is_gov", 37, c260360A2d, null);
        C21247917yk c21247917yk32 = new C21247917yk("category_node", 18, new C1607280rop(new C21247617yh("webcast.api.room.ListCategoryResponse.CategoryNode")), AFLambdaS328S0000000_30.get$arr$(48));
        C21247917yk c21247917yk33 = new C21247917yk("obs_audit_status", 17, new C21247617yh("webcast.api.room.GetObsAuditStatusResponse.AuditStatus"), AFLambdaS328S0000000_30.get$arr$(56));
        C21247917yk c21247917yk34 = new C21247917yk("activity", 22, new C21247617yh("webcast.api.room.CreateInfoResponse.Activity"), AFLambdaS328S0000000_30.get$arr$(42));
        C21247917yk c21247917yk35 = new C21247917yk("block_info", 24, new C1607280rop(new C21247617yh("webcast.api.room.BlockDetail")), AFLambdaS328S0000000_30.get$arr$(44));
        C21247917yk c21247917yk36 = new C21247917yk("live_guide_intercept_strategy", 104, c260330A2a, null);
        C21247917yk c21247917yk37 = new C21247917yk("bubble_info", 105, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ItemBubbleInfo")), AFLambdaS328S0000000_30.get$arr$(46));
        C21247917yk c21247917yk38 = new C21247917yk("is_not_block_create_global", 51, c260360A2d, null);
        C21247917yk c21247917yk39 = new C21247917yk("user_verified_type", 26, c260390A2g, null);
        C21247917yk c21247917yk40 = new C21247917yk("audience_display_type", 40, c260330A2a, null);
        C21247917yk c21247917yk41 = new C21247917yk("commodity_no_filter", 43, c260330A2a, null);
        C21247917yk c21247917yk42 = new C21247917yk("is_commodity_no_filter_default_open", 50, c260360A2d, null);
        C21247917yk c21247917yk43 = new C21247917yk("visibility_range", 30, c260330A2a, null);
        C21247917yk c21247917yk44 = new C21247917yk("first_message_id", 33, c260390A2g, null);
        C21247917yk c21247917yk45 = new C21247917yk("public_area_config", 61, new C21247617yh("webcast.api.room.CreateInfoResponse.PublicAreaConfig"), AFLambdaS301S0000000_5.get$arr$(404));
        C21247917yk c21247917yk46 = new C21247917yk("anchor_info", 100, new C21247617yh("webcast.api.room.CreateInfoResponse.AnchorInfo"), AFLambdaS301S0000000_5.get$arr$(395));
        C21247917yk c21247917yk47 = new C21247917yk("audience_linkmic_info", 62, new C21247617yh("webcast.api.room.AudienceLinkmicInfo"), AFLambdaS328S0000000_30.get$arr$(43));
        C21247917yk c21247917yk48 = new C21247917yk("disable_info", 103, new C21247617yh("webcast.api.room.DisableInfo"), AFLambdaS301S0000000_5.get$arr$(401));
        C21247917yk c21247917yk49 = new C21247917yk("config_info", 101, new C21247617yh("webcast.api.room.CreateInfoResponse.ConfigInfo"), AFLambdaS328S0000000_30.get$arr$(49));
        C21247917yk c21247917yk50 = new C21247917yk("replay_setting", 27, new C21247617yh("webcast.data.ReplaySetting"), AFLambdaS328S0000000_30.get$arr$(59));
        C21247917yk c21247917yk51 = new C21247917yk("dou_coin_count", 34, c0a2z, null);
        C21247917yk c21247917yk52 = new C21247917yk("urge_count", 35, c0a2z, null);
        C21247917yk c21247917yk53 = new C21247917yk("rank_anchor_hour", 39, c0a2z, null);
        C21247917yk c21247917yk54 = new C21247917yk("preview_stream", 42, new C21247617yh("webcast.api.room.PreviewStreamInfo"), AFLambdaS328S0000000_30.get$arr$(58));
        C21247917yk c21247917yk55 = new C21247917yk("book_count", 44, c0a2z, null);
        C21247917yk c21247917yk56 = new C21247917yk("is_vip", 45, c260360A2d, null);
        C21247917yk c21247917yk57 = new C21247917yk("starInfo", 52, new C21247617yh("webcast.api.room.CreateInfoResponse.StarInfo"), AFLambdaS301S0000000_5.get$arr$(408));
        C21247917yk c21247917yk58 = new C21247917yk("paid_live_info", 48, new C21247617yh("webcast.api.room.PaidLiveInfo"), AFLambdaS328S0000000_30.get$arr$(57));
        C21247917yk c21247917yk59 = new C21247917yk("pc_live_permission_apply_status", 46, c260330A2a, null);
        C21247917yk c21247917yk60 = new C21247917yk("pc_live_permission_apply_button_text", 47, c260390A2g, null);
        C21247917yk c21247917yk61 = new C21247917yk("desire_info", 49, new C21247617yh("webcast.api.room.DesireInfo"), AFLambdaS301S0000000_5.get$arr$(400));
        C21247917yk c21247917yk62 = new C21247917yk("fans_club_config", 55, new C21247617yh("webcast.api.room.CreateInfoResponse.FansClubConfig"), AFLambdaS301S0000000_5.get$arr$(402));
        C21247917yk c21247917yk63 = new C21247917yk("create_page_config", 56, new C21247617yh("webcast.api.room.CreateInfoResponse.CreatePageConfig"), AFLambdaS328S0000000_30.get$arr$(52));
        C21247917yk c21247917yk64 = new C21247917yk("anchor_monitor_info", 58, new C21247617yh("webcast.api.room.CreateInfoResponse.AnchorMonitorInfo"), AFLambdaS301S0000000_5.get$arr$(397));
        C21247917yk c21247917yk65 = new C21247917yk("component_config", CameraPositionSearchWaitTime.DEFAULT, new C1607300ror(c260330A2a, new C21247617yh("webcast.api.room.ComponentConfig")), AFLambdaS301S0000000_5.get$arr$(399));
        C21247917yk c21247917yk66 = new C21247917yk("top_area_component", 201, new C21247617yh("webcast.api.room.TopAreaComponent"), AFLambdaS328S0000000_30.get$arr$(60));
        C21247917yk c21247917yk67 = new C21247917yk("customer_service_component", 207, new C21247617yh("webcast.api.room.CustomerServiceComponent"), AFLambdaS328S0000000_30.get$arr$(53));
        C21247917yk c21247917yk68 = new C21247917yk("create_button_component", 203, new C21247617yh("webcast.api.room.CreateButtonComponent"), AFLambdaS328S0000000_30.get$arr$(50));
        C21247917yk c21247917yk69 = new C21247917yk("create_mode_component", 204, new C21247617yh("webcast.api.room.CreateModeComponent"), AFLambdaS328S0000000_30.get$arr$(51));
        C21247917yk c21247917yk70 = new C21247917yk("bottom_toolbar_component", 205, new C21247617yh("webcast.api.room.BottomToolBarComponent"), AFLambdaS328S0000000_30.get$arr$(45));
        C21247917yk c21247917yk71 = new C21247917yk("category_component", 206, new C21247617yh("webcast.api.room.CategoryComponent"), AFLambdaS328S0000000_30.get$arr$(47));
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk62, c21247917yk27, c21247917yk35, c21247917yk49, new C21247917yk("live_topic_component", 209, new C21247617yh("webcast.api.room.LiveTopicComponent"), AFLambdaS328S0000000_30.get$arr$(55)), c21247917yk2, c21247917yk44, c21247917yk48, c21247917yk32, c21247917yk45, c21247917yk46, new C21247917yk("room_intro_info", 107, new C21247617yh("webcast.api.room.CreateInfoResponse.RoomIntroInfo"), AFLambdaS301S0000000_5.get$arr$(406)), c21247917yk66, c21247917yk17, c21247917yk30, c21247917yk16, c21247917yk29, c21247917yk53, c21247917yk9, c21247917yk54, c21247917yk56, c21247917yk11, c21247917yk58, c21247917yk, c21247917yk12, c21247917yk43, c21247917yk6, c21247917yk22, c21247917yk40, c21247917yk28, c21247917yk19, c21247917yk52, c21247917yk26, c21247917yk50, c21247917yk5, c21247917yk3, c21247917yk10, c21247917yk15, c21247917yk34, c21247917yk64, c21247917yk57, c21247917yk4, c21247917yk23, c21247917yk70, c21247917yk25, c21247917yk18, c21247917yk55, c21247917yk69, c21247917yk41, c21247917yk51, c21247917yk14, c21247917yk31, c21247917yk67, c21247917yk68, c21247917yk39, c21247917yk36, c21247917yk21, c21247917yk13, c21247917yk38, c21247917yk63, new C21247917yk("activity_declaration", 60, new C21247617yh("webcast.api.room.ActivityDeclaration"), AFLambdaS301S0000000_5.get$arr$(393)), c21247917yk24, c21247917yk60, c21247917yk37, c21247917yk33, c21247917yk42, c21247917yk59, c21247917yk20, c21247917yk47, c21247917yk65, c21247917yk61, c21247917yk71, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomCreateInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CreateInfoResponse.CreateInfo");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 74);
        G2 = new C21247717yi(RoomCreateInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final PushStreamInfo LJI(LiveMode liveMode) {
        int value = -1;
        if (liveMode != null) {
            int i = C04WJ.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                value = LiveTabEnum.ThirdPartyTab.getValue();
                            }
                        } else {
                            value = LiveTabEnum.ScreenShotTab.getValue();
                        }
                    } else {
                        value = LiveTabEnum.MediaTab.getValue();
                    }
                } else {
                    value = LiveTabEnum.AudioTab.getValue();
                }
            } else {
                value = LiveTabEnum.NormalTab.getValue();
            }
        }
        Map<Long, PushStreamInfo> map = this.r;
        if (map != null) {
            return map.get(Long.valueOf(value));
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomCreateInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        Boolean bool = Boolean.FALSE;
        this.l = bool;
        this.u = new ArrayList();
        this.v = 0L;
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.B = bool;
        this.F = new ArrayList();
        this.I = new ArrayList();
        this.K = new HashMap();
        this.N = 99;
        this.f5571O = 1;
        this.R = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.V1 = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, G2);
        if (this.r == null) {
            this.r = new LinkedHashMap();
        }
        if (this.u == null) {
            this.u = new ArrayList();
        }
        if (this.x == null) {
            this.x = new ArrayList();
        }
        if (this.y == null) {
            this.y = new ArrayList();
        }
        if (this.I == null) {
            this.I = new ArrayList();
        }
        if (this.K == null) {
            this.K = new LinkedHashMap();
        }
        if (this.b2 == null) {
            this.b2 = new LinkedHashMap();
        }
    }
}
