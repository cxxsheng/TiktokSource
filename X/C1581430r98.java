package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.OGCFixedCommentSectionProvider;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581430r98 implements InterfaceC1019240cWN {
    public final C297770Bf2 LIZ;
    public final C1581450r9A LIZIZ;

    @Override // X.InterfaceC1019240cWN
    public final AbstractC1019250cWO LIZIZ() {
        return new AbstractC1019250cWO() { // from class: X.0r97
            @Override // X.AbstractC1019250cWO
            public final CharSequence LIZ() {
                return "表情";
            }

            @Override // X.AbstractC1019250cWO
            public final void LIZJ() {
            }

            @Override // X.AbstractC1019250cWO
            public final void LIZIZ() {
                C1578560r4V c1578560r4V;
                C1581450r9A c1581450r9A = this.LIZ.LIZIZ;
                if (c1581450r9A != null && (c1578560r4V = c1581450r9A.LIZIZ) != null) {
                    c1578560r4V.LJ(ExpressionSection.EnterType.CLICK);
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_shortcut_message_panel_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_type", "emoji")), new C274780Aj3(), IRoom.class);
            }
        };
    }

    @Override // X.InterfaceC1019240cWN
    public final View LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1581450r9A c1581450r9A = this.LIZIZ;
        if (c1581450r9A != null) {
            return c1581450r9A.LIZ(context);
        }
        return new FrameLayout(context);
    }

    public C1581430r98(final OGCFixedCommentSectionProvider oGCFixedCommentSectionProvider) {
        FixedChatInfo fixedChatInfoBZ;
        InterfaceC1702406ep<InterfaceC1575530qzc> interfaceC1702406epDr;
        InterfaceC1575530qzc value;
        C297770Bf2 c297770Bf2 = new C297770Bf2();
        this.LIZ = c297770Bf2;
        InterfaceC1581650r9U interfaceC1581650r9U = new InterfaceC1581650r9U() { // from class: X.0r9E
            @Override // X.InterfaceC1581650r9U
            public final void LIZ() {
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZJ(String str, String str2) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LIZLLL(IActivityEmoji iActivityEmoji) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LJFF(FusionEmoji fusionEmoji) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LJI(String str) {
            }

            @Override // X.InterfaceC1581650r9U
            public final void sendMsg() {
            }

            @Override // X.InterfaceC1581650r9U
            public final Object LJ() {
                AbstractC1582200rAN abstractC1582200rAN = oGCFixedCommentSectionProvider.LIZJ;
                if (abstractC1582200rAN != null) {
                    return abstractC1582200rAN.LJJIL();
                }
                return null;
            }

            @Override // X.InterfaceC1581650r9U
            public final void dismissDialog() {
                AbstractC1582200rAN abstractC1582200rAN = oGCFixedCommentSectionProvider.LIZJ;
                if (abstractC1582200rAN != null) {
                    abstractC1582200rAN.LJJIII();
                }
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZIZ(BaseEmoji baseEmoji, String str) {
                AbstractC1582200rAN abstractC1582200rAN = oGCFixedCommentSectionProvider.LIZJ;
                if (abstractC1582200rAN != null) {
                    abstractC1582200rAN.LIZIZ(baseEmoji, str, abstractC1582200rAN.LJIIIZ);
                }
            }
        };
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(oGCFixedCommentSectionProvider.LIZ, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epDr = interfaceC1583400rCJLIZ.Dr()) != null && (value = interfaceC1702406epDr.getValue()) != null) {
            fixedChatInfoBZ = value.BZ();
        } else {
            fixedChatInfoBZ = null;
        }
        this.LIZIZ = new C1581450r9A(fixedChatInfoBZ);
        c297770Bf2.Zk1().setValue(interfaceC1581650r9U);
    }

    @Override // X.InterfaceC1019240cWN
    public final InterfaceC1019260cWP LIZ(final Context context, final View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        return new InterfaceC1019260cWP() { // from class: X.0r9B
            @Override // X.InterfaceC1019260cWP
            public final void bind() {
                C1581450r9A c1581450r9A = this.LIZ.LIZIZ;
                if (c1581450r9A != null) {
                    ((C1581470r9C) c1581450r9A.LIZJ(context, view)).LIZIZ(this.LIZ.LIZ);
                }
            }

            @Override // X.InterfaceC1019260cWP
            public final View getRootView() {
                View view2;
                C1581450r9A c1581450r9A = this.LIZ.LIZIZ;
                if (c1581450r9A == null || (view2 = ((C1581470r9C) c1581450r9A.LIZJ(context, view)).LIZ) == null) {
                    return view;
                }
                return view2;
            }

            @Override // X.InterfaceC1019260cWP
            public final void unbind() {
                C1581450r9A c1581450r9A = this.LIZ.LIZIZ;
                if (c1581450r9A != null) {
                    ((C1581470r9C) c1581450r9A.LIZJ(context, view)).unbind();
                }
            }
        };
    }
}
