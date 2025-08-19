package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C04YG;
import X.C07BO;
import X.C1438100nPx;
import X.C1486650ogG;
import X.C1FXX;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1606730rnw;
import X.InterfaceC21058917Mi;
import X.InterfaceC2370151HjW;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserHonor;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public final class ToolbarBubble implements InterfaceC2370151HjW<IconBubbleCommand> {
    public static final /* synthetic */ int LJFF = 0;
    public final Context LIZ;
    public final View LIZIZ;
    public final CompositeDisposable LIZJ;
    public C1438100nPx LIZLLL;
    public int LJ;

    @Override // X.InterfaceC2370151HjW
    public final void dismiss() {
        C1438100nPx c1438100nPx = this.LIZLLL;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        this.LIZLLL = null;
        this.LIZJ.dispose();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarBubble@");
        sb.append(KotlinUtilsKt.LIZLLL(this));
        sb.append("(anchorView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ToolbarBubble(Context context, View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.LIZ = context;
        this.LIZIZ = anchorView;
        this.LIZJ = new CompositeDisposable();
    }

    @Override // X.InterfaceC2370151HjW
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void LIZ(final IconBubbleCommand command, final C07BO clickCallback, final C1FXX livePopupCallback) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        Intrinsics.checkNotNullParameter(livePopupCallback, "livePopupCallback");
        View view = this.LIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() != null && view.getApplicationWindowToken() != null) {
            Map map = command.LJIIIIZZ;
            if (map == null) {
                map = new HashMap();
            }
            if (command.LJII == 11) {
                Object obj = map.get("prop_id");
                if (obj != null) {
                    PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_PK_PROPCARD_SHOW_CACHE;
                    Map mapLIZ = pluginProperty.LIZ();
                    Object obj2 = mapLIZ.get(obj);
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(obj2, bool)) {
                        Intrinsics.checkNotNull(mapLIZ);
                        mapLIZ.put(obj, bool);
                        C289910BHu.LJ(pluginProperty, mapLIZ);
                    }
                }
            }
            final long j = command.LIZLLL;
            final View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d42ea, (ViewGroup) null);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jys);
            final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jyr);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j0i);
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            final Function2<Drawable, Boolean, Unit> function2 = new Function2<Drawable, Boolean, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble$show$onBackgroundReady$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00f7  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.graphics.drawable.Drawable r23, java.lang.Boolean r24) {
                    /*
                        Method dump skipped, instructions count: 885
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble$show$onBackgroundReady$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }

                public static final void LIZ(float f, float f2, View view2) {
                    LinearLayout.LayoutParams layoutParams;
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.gravity = 5;
                        layoutParams.rightMargin = (int) ((f + f2) - (view2.getMeasuredWidth() / 2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                }
            };
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble$show$useDefaultBackground$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                    Drawable drawable = this.this$0.LIZ.getResources().getDrawable(R.drawable.__res_0x7f0863c5);
                    intRef.element = (int) UIUtils.dip2Px(this.this$0.LIZ, 14.5f);
                    intRef2.element = (int) UIUtils.dip2Px(this.this$0.LIZ, 6.5f);
                    Function2<Drawable, Boolean, Unit> function22 = function2;
                    Intrinsics.checkNotNull(drawable);
                    function22.invoke(drawable, Boolean.TRUE);
                    return Unit.INSTANCE;
                }
            };
            IImageModel iImageModel = command.LJ;
            if (iImageModel != null && iImageModel.isValid()) {
                ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                IImageModel iImageModel2 = command.LJ;
                InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.07a9
                    @Override // X.InterfaceC1606730rnw
                    public final void onFail() {
                        function0.invoke();
                    }

                    @Override // X.InterfaceC1606730rnw
                    public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                        Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                        function2.invoke(ninePatchDrawable, Boolean.FALSE);
                    }
                };
                companion.getClass();
                ResizableImageLoader.Companion.LIZ(textView, iImageModel2, interfaceC1606730rnw, 0.0f);
                return;
            }
            function0.invoke();
            return;
        }
        dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(int i, String str, Map map) {
        User value;
        String idStr;
        Integer numValueOf;
        Map<String, String> map2;
        String str2;
        UserHonor userHonor;
        InterfaceC1162204Zt<User> user;
        String str3 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (user = roomContextLIZLLL.getUser()) != null) {
            value = user.getValue();
        } else {
            value = null;
        }
        Pair[] pairArr = new Pair[5];
        if (value != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[0] = TuplesKt.to("user_id", idStr);
        if (value != null && (userHonor = value.getUserHonor()) != null) {
            numValueOf = Integer.valueOf(userHonor.getLevel());
        } else {
            numValueOf = null;
        }
        pairArr[1] = TuplesKt.to("privilege_level", String.valueOf(numValueOf));
        pairArr[2] = TuplesKt.to("location_from", "bottom");
        pairArr[3] = TuplesKt.to("privilege_from", String.valueOf(i));
        pairArr[4] = TuplesKt.to("bubble_show_times", String.valueOf(this.LJ));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService();
        if (revLinkControlService == null || (map2 = revLinkControlService.LJIILIIL()) == null) {
            map2 = new HashMap<>();
        }
        mapMutableMapOf.putAll(map2);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (true) {
                str2 = "";
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value2 = entry.getValue();
                if (value2 != 0) {
                    str2 = value2;
                }
                mapMutableMapOf.put(key, str2);
            }
            Object obj = map.get(PushMessageHelper.MESSAGE_TYPE);
            if (obj == null) {
                obj = "";
            }
            mapMutableMapOf.put(MiPushMessage.KEY_CONTENT, obj);
            if (i == 3) {
                Object obj2 = map.get("bubble_info");
                if (obj2 == null) {
                    obj2 = "";
                }
                mapMutableMapOf.put("bubble_info", obj2);
            }
            Object obj3 = map.get("prop_id");
            if (obj3 != 0) {
                str2 = obj3;
            }
            mapMutableMapOf.put("prop_id", str2);
        }
        if (Intrinsics.areEqual(str, "show")) {
            str3 = "livesdk_room_bubble_show";
        } else if (Intrinsics.areEqual(str, "click")) {
            str3 = "livesdk_room_bubble_click";
        }
        if (i == 14) {
            mapMutableMapOf.put(PushMessageHelper.MESSAGE_TYPE, "room_grouppk_matching");
        }
        if (str3 != null) {
            C2359291HGy.LIZLLL().sendLog(str3, mapMutableMapOf, Room.class, C274780Aj3.class);
        }
    }
}
