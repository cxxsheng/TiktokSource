package com.bytedance.android.livesdk.interactivity.comment.newinput.provider;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C1426705bS;
import X.C1581430r98;
import X.C1674706aM;
import X.C274780Aj3;
import X.InterfaceC1019240cWN;
import X.InterfaceC1426605bR;
import X.InterfaceC1575530qzc;
import X.InterfaceC1582650rB6;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.interactivity.api.input.viewpager.InputSectionBoard;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.EmojiDetail;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.interactivity.comment.input.OGCFixedCommentAdapter;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.OGCFixedCommentSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.view.ScaleAlphaLinearLayoutManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OGCFixedCommentSectionProvider implements InterfaceC1582650rB6<OGCFixedCommentSectionController, Object> {
    public final DataCenter LIZ;
    public final InputSectionType LIZIZ = InputSectionType.OGC_FIXED_INPUT;
    public AbstractC1582200rAN LIZJ;
    public OGCFixedCommentSectionController LIZLLL;
    public View LJ;

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZLLL;
    }

    public OGCFixedCommentSectionProvider(DataCenter dataCenter) {
        this.LIZ = dataCenter;
        new CompositeDisposable();
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) throws Resources.NotFoundException {
        InterfaceC1702406ep<InterfaceC1575530qzc> interfaceC1702406epDr;
        InterfaceC1575530qzc value;
        FixedChatInfo fixedChatInfoBZ;
        List<EmojiDetail> list;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZJ = panelBridge;
        View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4265, (ViewGroup) null);
        this.LJ = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        OGCFixedCommentSectionController oGCFixedCommentSectionController = new OGCFixedCommentSectionController(this, viewInflate, panelBridge);
        final OGCFixedCommentSectionProvider oGCFixedCommentSectionProvider = oGCFixedCommentSectionController.e;
        final C1426705bS c1426705bS = oGCFixedCommentSectionController.d;
        List<InterfaceC1019240cWN> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1019240cWN(oGCFixedCommentSectionProvider, c1426705bS) { // from class: X.0r99
            public final InterfaceC1426605bR LIZ;
            public final /* synthetic */ OGCFixedCommentSectionProvider LIZIZ;

            @Override // X.InterfaceC1019240cWN
            public final AbstractC1019250cWO LIZIZ() {
                return new AbstractC1019250cWO() { // from class: X.0mva
                    @Override // X.AbstractC1019250cWO
                    public final CharSequence LIZ() {
                        return "评论";
                    }

                    @Override // X.AbstractC1019250cWO
                    public final void LIZJ() {
                    }

                    @Override // X.AbstractC1019250cWO
                    public final void LIZIZ() {
                        MiddlewareLiveLogger.inst().sendLog("livesdk_shortcut_message_panel_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_type", "message")), new C274780Aj3(), IRoom.class);
                    }
                };
            }

            @Override // X.InterfaceC1019240cWN
            public final View LIZJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                RecyclerView recyclerView = new RecyclerView(context);
                recyclerView.setAdapter(new OGCFixedCommentAdapter(this.LIZ, this.LIZIZ.LIZ));
                ScaleAlphaLinearLayoutManager scaleAlphaLinearLayoutManager = new ScaleAlphaLinearLayoutManager(context);
                scaleAlphaLinearLayoutManager.c = 1.0f;
                scaleAlphaLinearLayoutManager.b = 0.8f;
                scaleAlphaLinearLayoutManager.d = 0.8f;
                recyclerView.setLayoutManager(scaleAlphaLinearLayoutManager);
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05UL
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b2f) / 4;
                        outRect.top = iLJIIIIZZ;
                        outRect.bottom = iLJIIIIZZ;
                    }
                });
                return recyclerView;
            }

            {
                Intrinsics.checkNotNullParameter(c1426705bS, "actionHandler");
                this.LIZIZ = oGCFixedCommentSectionProvider;
                this.LIZ = c1426705bS;
            }

            @Override // X.InterfaceC1019240cWN
            public final InterfaceC1019260cWP LIZ(Context context, final View view) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(view, "view");
                return new InterfaceC1019260cWP() { // from class: X.0r9F
                    @Override // X.InterfaceC1019260cWP
                    public final void bind() {
                    }

                    @Override // X.InterfaceC1019260cWP
                    public final void unbind() {
                    }

                    @Override // X.InterfaceC1019260cWP
                    public final View getRootView() {
                        return view;
                    }
                };
            }
        });
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(oGCFixedCommentSectionController.e.LIZ, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epDr = interfaceC1583400rCJLIZ.Dr()) != null && (value = interfaceC1702406epDr.getValue()) != null && (fixedChatInfoBZ = value.BZ()) != null && (list = fixedChatInfoBZ.b) != null && (!list.isEmpty())) {
            OGCFixedCommentSectionProvider oGCFixedCommentSectionProvider2 = oGCFixedCommentSectionController.e;
            AbstractC1582200rAN abstractC1582200rAN = oGCFixedCommentSectionProvider2.LIZJ;
            if (abstractC1582200rAN != null) {
                abstractC1582200rAN.LJJIJL();
            }
            listMutableListOf.add(new C1581430r98(oGCFixedCommentSectionProvider2));
        }
        InputSectionBoard inputSectionBoard = (InputSectionBoard) oGCFixedCommentSectionController.c.getValue();
        if (inputSectionBoard != null) {
            inputSectionBoard.LIZ(listMutableListOf);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_shortcut_message_panel_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_type", "message")), new C274780Aj3(), IRoom.class);
        this.LIZLLL = oGCFixedCommentSectionController;
        return viewInflate;
    }

    public final class OGCFixedCommentSectionController extends AbstractC1581920r9v {
        public final Lazy c;
        public final C1426705bS d;
        public final /* synthetic */ OGCFixedCommentSectionProvider e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r0v4, types: [X.05bS] */
        public OGCFixedCommentSectionController(OGCFixedCommentSectionProvider oGCFixedCommentSectionProvider, View view, final AbstractC1582200rAN panelBridge) {
            super(view, panelBridge);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
            this.e = oGCFixedCommentSectionProvider;
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS557S0200000_32(view, oGCFixedCommentSectionProvider, 49));
            this.d = new InterfaceC1426605bR() { // from class: X.05bS
                @Override // X.InterfaceC1426605bR
                public final void LIZ(String fixedString) {
                    Intrinsics.checkNotNullParameter(fixedString, "fixedString");
                    EditText editText = panelBridge.LJIIIZ;
                    if (editText != null) {
                        editText.setText(fixedString);
                    }
                    panelBridge.LJJLIIIJILLIZJL();
                }
            };
        }
    }
}
