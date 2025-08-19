package X;

import Y.ACListenerS71S0100000_34;
import Y.ASListenerS23S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM;
import com.ss.android.ugc.aweme.emoji.experiment.IMEnableEmojiPanelUp;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiAddRecommendModuleExp;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vGX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739780vGX extends C1739790vGY {
    public static final /* synthetic */ int G = 0;
    public boolean F;

    @Override // X.C1739790vGY
    public final int LLLLZLLIL() {
        EmojiChooseParams emojiChooseParams = this.y;
        if (!emojiChooseParams.isCommentChoosePanel && emojiChooseParams.getCallerType() != 0) {
            return super.LLLLZLLIL();
        }
        return (int) UIUtils.dip2Px(this.x, 80.0f);
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        return LLLLZLLIL();
    }

    @Override // X.C1739790vGY
    public final C2259681DPv LLLZ(boolean z) {
        return new C2259681DPv(-1, 0, 0, -1, 0, 0, 0, 0, true, 192);
    }

    @Override // X.C1739790vGY, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.mShowFooter && i == getBasicItemCount()) {
            return Integer.MIN_VALUE;
        }
        return super.getItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new ASListenerS23S0100000_34(this, 1));
    }

    @Override // X.C1739790vGY, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1737600vD1) {
            LLLZZ(null);
        } else {
            if (!(holder instanceof BigEmoticonHolder)) {
                return;
            }
            LLLZZ((BigEmoticonHolder) holder);
        }
    }

    public final void LLLZZ(BigEmoticonHolder bigEmoticonHolder) {
        String enterFrom;
        String chatType;
        long jLongValue;
        Long toUserId;
        BaseEmoji baseEmoji;
        Emoji detailEmoji;
        if (!this.z.LJ) {
            return;
        }
        if (bigEmoticonHolder != null && (baseEmoji = bigEmoticonHolder.c) != null && (detailEmoji = baseEmoji.getDetailEmoji()) != null && detailEmoji.getStickerType() == 2) {
            return;
        }
        this.F = true;
        String convId = null;
        if (this.y.isIMScene()) {
            if (this.y.isIMHalfScreen) {
                enterFrom = "chat_half";
            } else {
                enterFrom = "chat";
            }
        } else if (this.y.isCommentScene()) {
            enterFrom = UGCMonitor.EVENT_COMMENT;
        } else {
            EmojiExtParams emojiExtParams = this.y.extParams;
            if (emojiExtParams != null) {
                enterFrom = emojiExtParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
        }
        C1739040vFL c1739040vFL = new C1739040vFL();
        c1739040vFL.LIZ.LIZ = enterFrom;
        EmojiExtParams emojiExtParams2 = this.y.extParams;
        if (emojiExtParams2 != null) {
            chatType = emojiExtParams2.getChatType();
        } else {
            chatType = null;
        }
        c1739040vFL.LIZ.LJIIJ = chatType;
        EmojiExtParams emojiExtParams3 = this.y.extParams;
        if (emojiExtParams3 != null) {
            convId = emojiExtParams3.getConvId();
        }
        c1739040vFL.LIZ.LJIIIIZZ = convId;
        EmojiExtParams emojiExtParams4 = this.y.extParams;
        if (emojiExtParams4 != null && (toUserId = emojiExtParams4.getToUserId()) != null) {
            jLongValue = toUserId.longValue();
        } else {
            jLongValue = 0;
        }
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LJIIJJI = jLongValue;
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        if (!EmojiBusinessMobHelper.LIZJ) {
            EmojiBusinessMobHelper.LIZJ = true;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("enter_from", c1739000vFH.LIZ);
            c1849320y7DLJI.LJJIFFI("enter_method", "favorite_recommend");
            c1849320y7DLJI.LJJIFFI("chat_type", c1739000vFH.LJIIJ);
            c1849320y7DLJI.LJJIFFI("conversation_id", c1739000vFH.LJIIIIZZ);
            c1849320y7DLJI.LJIJJLI(c1739000vFH.LJIIJJI, "to_user_id");
            platformAbility.getMobEvent().onEventV3("favorite_recommend_emoji_show", c1849320y7DLJI.builder());
        }
    }

    @Override // X.C1739790vGY
    public final int LLLLZLLLI(int i, int i2) {
        if (getItemViewType(i) == 11) {
            return i2;
        }
        return super.LLLLZLLLI(i, i2);
    }

    @Override // X.C1739790vGY
    public final boolean LLLZIIL(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        int i = baseEmoji.LIZ;
        holder.getClass();
        if (BigEmoticonHolder.s2(i) || baseEmoji.LJIIJ == 12) {
            return false;
        }
        return super.LLLZIIL(holder, baseEmoji);
    }

    @Override // X.C1739790vGY
    public final RecyclerView.ViewHolder LLLZLL(int i, ViewGroup viewGroup) throws Throwable {
        if (i == 11) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f79, viewGroup, false);
            Context context = this.x;
            EmojiChooseParams emojiChooseParams = this.y;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1737600vD1(context, emojiChooseParams, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        return super.LLLZLL(i, viewGroup);
    }

    @Override // X.C1739790vGY
    public final void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
        Collection collection = this.mItems;
        if (collection != null && !collection.isEmpty() && viewHolder != null) {
            if (viewHolder instanceof C1739670vGM) {
                C1739670vGM c1739670vGM = (C1739670vGM) viewHolder;
                c1739670vGM.reset();
                String string = this.x.getString(R.string.__res_0x7f113b0d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c1739670vGM.h2(string);
                return;
            }
            if (viewHolder instanceof C1737600vD1) {
                C1737600vD1 c1737600vD1 = (C1737600vD1) viewHolder;
                View view = c1737600vD1.a;
                if (view != null) {
                    view.setVisibility(8);
                }
                DuxImageView duxImageView = c1737600vD1.b;
                if (duxImageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, null);
                }
                View view2 = c1737600vD1.a;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ACListenerS71S0100000_34 aCListenerS71S0100000_34 = new ACListenerS71S0100000_34(this, 2);
                DuxImageView duxImageView2 = c1737600vD1.b;
                if (duxImageView2 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, aCListenerS71S0100000_34);
                return;
            }
            super.LLLZL(i, viewHolder);
        }
    }

    @Override // X.C1739790vGY
    public final void LLLZI(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
        boolean z;
        Object obj;
        Object obj2;
        String convId;
        Long toUserId;
        String string;
        String enterFrom;
        EmojiExtParams emojiExtParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        int i = baseEmoji.LIZ;
        holder.getClass();
        boolean z2 = true;
        String convId2 = null;
        String str = "chat_half";
        if (BigEmoticonHolder.s2(i)) {
            AbstractC1739910vGk abstractC1739910vGk = this.z;
            Intrinsics.checkNotNull(abstractC1739910vGk, "null cannot be cast to non-null type com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM");
            SelfPageVM selfPageVM = (SelfPageVM) abstractC1739910vGk;
            Context context = selfPageVM.LJIIL.LIZ;
            if (C1741480vJH.LJIILLIIL(selfPageVM.LIZJ)) {
                C1745020vOz.LJII(context, R.string.__res_0x7f112b0d, 0, 12);
                return;
            }
            if (context instanceof Activity) {
                HashMap map = new HashMap();
                map.put("enter_method", "click_plus");
                if (selfPageVM.LIZJ.getCallerType() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    obj = "chat";
                } else {
                    obj = UGCMonitor.EVENT_COMMENT;
                }
                map.put(Scene.SCENE_SERVICE, obj);
                if (selfPageVM.LIZJ.getCallerType() == 0) {
                    obj2 = "chat";
                } else {
                    obj2 = UGCMonitor.EVENT_COMMENT;
                }
                map.put("enter_from", obj2);
                if (selfPageVM.LIZJ.getCallerType() == 0 && (emojiExtParams = selfPageVM.LIZJ.extParams) != null) {
                    Intrinsics.checkNotNull(emojiExtParams);
                    map.put("chat_type", emojiExtParams.getChatType());
                }
                if (selfPageVM.LIZJ.getCallerType() != 0) {
                    z2 = false;
                }
                String str2 = "";
                if (z2) {
                    if (!selfPageVM.LIZJ.isIMHalfScreen) {
                        str = "chat";
                    }
                } else if (!selfPageVM.LIZJ.isCommentScene()) {
                    str = "";
                } else {
                    str = UGCMonitor.EVENT_COMMENT;
                }
                EmojiExtParams emojiExtParams2 = selfPageVM.LIZJ.extParams;
                if (emojiExtParams2 != null && (enterFrom = emojiExtParams2.getEnterFrom()) != null) {
                    str = enterFrom;
                }
                map.put("mob_enter_from", str);
                map.put("collect_emoji_enter_method", "click_add_personal_upload");
                EmojiExtParams emojiExtParams3 = selfPageVM.LIZJ.extParams;
                if (emojiExtParams3 == null || (convId = emojiExtParams3.getConvId()) == null) {
                    convId = "";
                }
                map.put("conversation_id", convId);
                EmojiExtParams emojiExtParams4 = selfPageVM.LIZJ.extParams;
                if (emojiExtParams4 != null && (toUserId = emojiExtParams4.getToUserId()) != null && (string = toUserId.toString()) != null) {
                    str2 = string;
                }
                map.put("to_user_id", str2);
                Activity activity = (Activity) context;
                if (activity == null) {
                    return;
                }
                IIMInternalService.Companion.getClass();
                C1844710xzm.LIZ().getEmojiService().LIZLLL(activity, map);
                return;
            }
            SmartRouter.buildRoute(context, "//emoji_manager").open();
            return;
        }
        if (baseEmoji.LJIIJ == 12) {
            if (NoDoubleClickUtils.isDoubleClick(holder.itemView)) {
                return;
            }
            AbstractC1739910vGk abstractC1739910vGk2 = this.z;
            Intrinsics.checkNotNull(abstractC1739910vGk2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM");
            SelfPageVM selfPageVM2 = (SelfPageVM) abstractC1739910vGk2;
            selfPageVM2.getClass();
            IMLog.i("Mango_Danmu", "onDanmuEntranceClick SelfPageVM");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(selfPageVM2.LJIIL.LIZ, "//im/edit_danmaku_emoji");
            EmojiExtParams emojiExtParams5 = selfPageVM2.LIZJ.extParams;
            if (emojiExtParams5 != null) {
                convId2 = emojiExtParams5.getConvId();
            }
            smartRouteBuildRoute.withParam("conversation_id", convId2);
            if (!selfPageVM2.LIZJ.isIMHalfScreen) {
                str = "chat";
            }
            smartRouteBuildRoute.withParam("enter_from", str);
            smartRouteBuildRoute.withParam("enter_method", "click_favorite_emoji_panel");
            smartRouteBuildRoute.open();
            return;
        }
        super.LLLZI(holder, baseEmoji);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1739780vGX(Context ctx, EmojiChooseParams params, SelfPageVM pageVM) {
        super(ctx, params, pageVM);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageVM, "pageVM");
        this.mShowFooter = true;
    }

    @Override // X.C1739790vGY
    public final C2259671DPu LLLLZIL(C1739850vGe pageViewParams, C2259681DPv c2259681DPv, final int i) {
        final int iDip2Px;
        Intrinsics.checkNotNullParameter(pageViewParams, "pageViewParams");
        if (SelfEmojiAddRecommendModuleExp.LIZ()) {
            final int iIntValue = pageViewParams.LIZ(this.y.isLandscape).getSecond().intValue();
            final int i2 = C1739790vGY.E;
            if (IMEnableEmojiPanelUp.LIZ() && this.y.isIMScene() && !this.y.isLandscape) {
                iDip2Px = 0;
            } else {
                iDip2Px = (int) UIUtils.dip2Px(this.x, 16.0f);
            }
            final int iLLLLZLLIL = LLLLZLLIL();
            return new C2259671DPu(i, iIntValue, i2, iDip2Px, iLLLLZLLIL) { // from class: X.0khY
                public final int g;
                public final int h;
                public final int i;
                public final int j;
                public final int k;
                public Integer l;

                @Override // X.C2259671DPu
                public final int LIZLLL() {
                    return this.k;
                }

                @Override // X.C2259671DPu
                public final int LJ() {
                    return this.i;
                }

                @Override // X.C2259671DPu
                public final int LJFF() {
                    return this.g;
                }

                @Override // X.C2259671DPu
                public final int LJI() {
                    return this.j;
                }

                @Override // X.C2259671DPu
                public final int LJII() {
                    return this.h;
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0080 A[PHI: r1
                  0x0080: PHI (r1v3 int) = (r1v7 int), (r1v8 int) binds: [B:11:0x0046, B:10:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0084 A[PHI: r5
                  0x0084: PHI (r5v2 int) = (r5v1 int), (r5v6 int) binds: [B:30:0x0081, B:14:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
                @Override // X.C2259671DPu, androidx.recyclerview.widget.RecyclerView.ItemDecoration
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void getItemOffsets(android.graphics.Rect r8, android.view.View r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.State r11) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "outRect"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r0 = "view"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r0 = "parent"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        java.lang.String r0 = "state"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        int r4 = r10.getChildAdapterPosition(r9)
                        androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r10.getChildViewHolder(r9)
                        boolean r3 = r0 instanceof X.C1737600vD1
                        r5 = 1
                        r2 = 0
                        if (r3 == 0) goto L86
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                        r7.l = r0
                        if (r4 < 0) goto L43
                        int r0 = r7.g
                        if (r4 >= r0) goto L43
                        r0 = 16
                        float r1 = (float) r0
                        android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                        android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                        float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
                        int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                        r8.top = r0
                    L43:
                        r1 = 0
                        if (r3 != 0) goto L80
                    L46:
                        if (r1 == 0) goto L80
                        int r5 = r7.h
                        int r5 = r5 * r1
                        int r0 = r7.g
                        int r5 = r5 / r0
                    L4e:
                        int r6 = r7.g
                        int r0 = r6 + (-1)
                        if (r1 == r0) goto L84
                        int r3 = r7.h
                        int r0 = r1 + 1
                        int r0 = r0 * r3
                        int r0 = r0 / r6
                        int r3 = r3 - r0
                    L5b:
                        android.content.Context r0 = r9.getContext()
                        boolean r1 = X.C1069280dp5.LIZ(r0)
                        if (r1 == 0) goto L7e
                        r0 = r3
                    L66:
                        r8.left = r0
                        if (r1 != 0) goto L6b
                        r5 = r3
                    L6b:
                        r8.right = r5
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r10.getAdapter()
                        if (r0 == 0) goto L7d
                        int r1 = r4 + 1
                        int r0 = r0.getItemCount()
                        if (r1 != r0) goto L7d
                        r8.top = r2
                    L7d:
                        return
                    L7e:
                        r0 = r5
                        goto L66
                    L80:
                        r5 = 0
                        if (r3 != 0) goto L84
                        goto L4e
                    L84:
                        r3 = 0
                        goto L5b
                    L86:
                        java.lang.Integer r0 = r7.l
                        if (r0 == 0) goto La8
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                        int r0 = r0.intValue()
                        if (r4 <= r0) goto La8
                        java.lang.Integer r0 = r7.l
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                        int r0 = r0.intValue()
                        if (r4 <= r0) goto L43
                        int r0 = r7.i
                        r8.top = r0
                        int r1 = r4 + (-1)
                        int r0 = r7.g
                        int r1 = r1 % r0
                        goto L46
                    La8:
                        if (r4 < 0) goto Lb7
                        int r0 = r7.g
                        if (r4 >= r0) goto Lb7
                        int r0 = r7.j
                        r8.top = r0
                    Lb2:
                        int r0 = r7.g
                        int r1 = r4 % r0
                        goto L46
                    Lb7:
                        int r0 = r7.i
                        r8.top = r0
                        goto Lb2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1333690khY.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
                }

                {
                    super(i, iIntValue, i2, iDip2Px, iLLLLZLLIL, null);
                    this.g = i;
                    this.h = iIntValue;
                    this.i = i2;
                    this.j = iDip2Px;
                    this.k = iLLLLZLLIL;
                }
            };
        }
        return super.LLLLZIL(pageViewParams, c2259681DPv, i);
    }
}
