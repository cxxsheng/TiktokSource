package com.bytedance.android.gamecp.business.comment.edit.view;

import X.AbstractC19714811y3;
import X.C0XNL;
import X.C19713911xu;
import X.C19714111xw;
import X.C19714211xx;
import X.InterfaceC19714511y0;
import X.InterfaceC19715011y5;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.bytedance.android.gamecp.business.comment.data.CommentLabelMarkSpan;
import com.bytedance.android.gamecp.business.comment.edit.view.CommentEditText;
import com.bytedance.android.gamecp.business.comment.edit.view.CommentLabelsRecycleView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommentLabelsRecycleView extends RecyclerView {
    public final Lazy a;
    public final Lazy b;

    public final C19714211xx getLabelManager() {
        return getCommentLabelsManager();
    }

    public final C19713911xu getCommentEditorLabelAdapter() {
        return (C19713911xu) this.a.getValue();
    }

    public final C19714211xx getCommentLabelsManager() {
        return (C19714211xx) this.b.getValue();
    }

    public final void LJIJJLI(final CommentEditText editPanel) {
        Intrinsics.checkNotNullParameter(editPanel, "editPanel");
        getCommentEditorLabelAdapter().c = new ALambdaS512S0200000_39(this, editPanel, 6);
        editPanel.setOnBackKeyListener(new InterfaceC19715011y5(this) { // from class: X.11y1
            public final /* synthetic */ CommentLabelsRecycleView LIZIZ;

            @Override // X.InterfaceC19715011y5
            public final boolean onBack() {
                Object obj;
                Editable text = editPanel.getText();
                if (text == null) {
                    return false;
                }
                C19714211xx labelManager = this.LIZIZ.getLabelManager();
                labelManager.getClass();
                int selectionStart = Selection.getSelectionStart(text);
                int selectionEnd = Selection.getSelectionEnd(text);
                if (selectionStart != selectionEnd) {
                    return false;
                }
                Object[] spans = text.getSpans(selectionStart, selectionEnd, CommentLabelMarkSpan.class);
                Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                int length = spans.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        obj = spans[i];
                        if (text.getSpanEnd(obj) == selectionStart) {
                            break;
                        }
                        i++;
                    } else {
                        obj = null;
                        break;
                    }
                }
                CommentLabelMarkSpan commentLabelMarkSpan = (CommentLabelMarkSpan) obj;
                if (commentLabelMarkSpan == null) {
                    return false;
                }
                return labelManager.LIZ(text, commentLabelMarkSpan);
            }

            {
                this.LIZIZ = this;
            }
        });
        Editable text = editPanel.getText();
        if (text != null) {
            text.setSpan(new AbstractC19714811y3() { // from class: X.11y2
                @Override // android.text.SpanWatcher
                public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
                    if (obj instanceof CommentLabelMarkSpan) {
                        C19714211xx labelManager = this.a.getLabelManager();
                        Editable text2 = editPanel.getText();
                        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                        CommentLabelMarkSpan span = (CommentLabelMarkSpan) obj;
                        labelManager.getClass();
                        Intrinsics.checkNotNullParameter(span, "span");
                        labelManager.LIZ(text2, span);
                    }
                }
            }, 0, editPanel.length(), 18);
        }
        editPanel.setOnSelectionChangeListener(new InterfaceC19714511y0() { // from class: X.11xy
            @Override // X.InterfaceC19714511y0
            public final void LIZ(int i, int i2) {
                Editable text2;
                boolean z;
                C19714211xx labelManager = this.LIZ.getLabelManager();
                CommentEditText editText = editPanel;
                labelManager.getClass();
                Intrinsics.checkNotNullParameter(editText, "editText");
                if (!labelManager.LIZJ.isEmpty() && (text2 = editText.getText()) != null) {
                    Iterator it = ArrayIteratorKt.iterator(text2.getSpans(0, text2.length(), CommentLabelMarkSpan.class));
                    while (it.hasNext()) {
                        Object next = it.next();
                        int spanStart = text2.getSpanStart(next);
                        int spanEnd = text2.getSpanEnd(next);
                        if (i == i2 && spanStart <= i && i < spanEnd) {
                            i = spanEnd;
                            i2 = spanEnd;
                        } else {
                            if (spanStart + 1 <= i && i < spanEnd) {
                                z = true;
                                i = spanStart;
                            } else {
                                z = false;
                            }
                            if (spanStart <= i2 && i2 < spanEnd) {
                                i2 = spanEnd;
                            } else if (z) {
                            }
                        }
                        editText.setSelection(i, i2);
                    }
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.edi.v.CommentLabelsRecycleView", "com_bytedance_android_gamecp_business_comment_edit_view_CommentLabelsRecycleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(new C19714111xw(it.next()));
        }
        C19713911xu commentEditorLabelAdapter = getCommentEditorLabelAdapter();
        commentEditorLabelAdapter.getClass();
        ((ArrayList) commentEditorLabelAdapter.b).clear();
        ((ArrayList) commentEditorLabelAdapter.b).addAll(arrayList);
        commentEditorLabelAdapter.notifyDataSetChanged();
        getCommentEditorLabelAdapter().notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentLabelsRecycleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentLabelsRecycleView(Context context, AttributeSet attributeSet, int i) {
        SimpleItemAnimator simpleItemAnimator;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(context, 47));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 48));
        setAdapter(getCommentEditorLabelAdapter());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        setLayoutManager(linearLayoutManager);
        final int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(8);
        addItemDecoration(new RecyclerView.ItemDecoration(iLIZJ) { // from class: X.05TE
            public final int a;

            {
                this.a = iLIZJ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getLayoutManager() != null && parent.getChildAdapterPosition(view) != r0.getItemCount() - 1) {
                    outRect.right = this.a;
                }
            }
        });
        RecyclerView.ItemAnimator itemAnimator = getItemAnimator();
        if ((itemAnimator instanceof DefaultItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
    }
}
