package X;

import Y.ATListenerS640S0100000_34;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMExcMediaShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.NewHistoryMediaViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731740v3Z extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int f = 0;
    public final Fragment a;
    public Message b;
    public final Lazy c;
    public final NewHistoryMediaViewModel d;
    public final Lazy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1731740v3Z(Fragment fragment, final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            arguments.getInt("profileType");
        }
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 901));
        this.d = C1731630v3O.LIZ(fragment);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 565));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS640S0100000_34(new GestureDetector(itemView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0v3a
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f2, float f3) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Message message;
                String str;
                Intrinsics.checkNotNullParameter(e, "e");
                C1731740v3Z c1731740v3Z = this.a;
                View view = itemView;
                c1731740v3Z.getClass();
                if (!NoDoubleClickUtils.isDoubleClick(view) && (message = c1731740v3Z.b) != null) {
                    int iIntValue = ((Number) c1731740v3Z.c.getValue()).intValue();
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            str = "unknown";
                        } else {
                            str = "chat_share_content";
                        }
                    } else {
                        str = "chat_album";
                    }
                    if (ImAbNewReportV2Experiment.LIZ()) {
                        new C398070FcQ(message, str).report();
                    } else {
                        ChatProfileLogger.LJIIIIZZ(message, "detail_page");
                    }
                    EventBusWrapper.post(new C1707580uQb(message, "history", null));
                    NewHistoryMediaViewModel newHistoryMediaViewModel = c1731740v3Z.d;
                    Bundle bundle = new Bundle();
                    bundle.putString("chat_enter_from", str);
                    newHistoryMediaViewModel.al1(view, message, bundle);
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Aweme awemeEl1;
                boolean z;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLongPress(e);
                C1731740v3Z c1731740v3Z = this.a;
                View view = itemView;
                Message message = c1731740v3Z.b;
                if (message != null) {
                    boolean z2 = false;
                    if (CommonExtKt.LJIJ(message) && !IMExcMediaShareExp.LIZ()) {
                        return;
                    }
                    if (C575280MaZ.LIZIZ.contains(Integer.valueOf(message.getMsgType()))) {
                        awemeEl1 = new Aweme();
                        awemeEl1.setAwemeType(6000);
                        awemeEl1.setFakeResponse(true);
                        awemeEl1.setAid(message.getUuid());
                        awemeEl1.setExternalType(message.getMsgType() + 10000);
                        awemeEl1.setAid(String.valueOf(message.getIndex()));
                        awemeEl1.setGroupId(message.getUuid());
                    } else if (!c1731740v3Z.d.bl1(message) || (awemeEl1 = c1731740v3Z.d.el1(C1731290v2q.LIZLLL(message))) == null) {
                        return;
                    }
                    if (awemeEl1.getAwemeType() == 6000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        BaseContent baseContentLJIJ = C1754270vdu.LIZIZ().LJIJ(message);
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        Context contextLIZJ = C1740710vI2.LIZJ();
                        Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
                        C575270MaY c575270MaYLJJLIIIJJIZ = iChatRoomServiceLIZIZ.LJJLIIIJJIZ(contextLIZJ, message, baseContentLJIJ);
                        if (c575270MaYLJJLIIIJJIZ != null) {
                            z2 = c575270MaYLJJLIIIJJIZ.LIZLLL;
                        }
                        MessageExtKt.LJIIJJI(awemeEl1, message, "edit_chat_album", true);
                        InterfaceC1848850y6S commonFeed = PlatformAbility.LIZIZ.getCommonFeed();
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        commonFeed.LJIIJ(context, awemeEl1, z2, C1750770vYG.LIZIZ(message));
                        return;
                    }
                    IShareAbility share = PlatformAbility.LIZIZ.getShare();
                    Context context2 = c1731740v3Z.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    share.showSocialActionsPanel(awemeEl1, context2, c1731740v3Z.a, "chat_setting");
                }
            }
        }), 23));
    }
}
