package X;

import Y.ACListenerS13S0300000_12;
import Y.ACListenerS49S0100000_12;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.FixTemplateSubtitleBug;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleItemEditText;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0lhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372310lhq extends RecyclerView.Adapter<C545160LJn> {
    public int a;
    public RecyclerView d;
    public InterfaceC1372370lhw e;
    public InterfaceC1372350lhu f;
    public int b = -1;
    public ArrayList<UtteranceWithWords> c = new ArrayList<>();
    public final C1372290lho g = new C0LJJ() { // from class: X.0lho
        @Override // X.C0LJJ
        public final void LIZLLL(C545160LJn viewHolder) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            this.LIZ.LLLLJI(viewHolder.getAdapterPosition());
        }

        @Override // X.C0LJJ
        public final void LIZJ(C545160LJn viewHolder) {
            UtteranceWithWords utteranceWithWords;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            final C1372310lhq c1372310lhq = this.LIZ;
            final int adapterPosition = viewHolder.getAdapterPosition();
            UtteranceWithWords utteranceWithWords2 = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(c1372310lhq.c, adapterPosition - 1);
            if (utteranceWithWords2 != null && (utteranceWithWords = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(c1372310lhq.c, adapterPosition)) != null && utteranceWithWords.getText().length() + utteranceWithWords2.getText().length() <= ABManager.getInstance().getIntValue(true, "subtitle_max_chars_for_single_line", 31744, 100)) {
                final int length = utteranceWithWords2.getText().length();
                ArrayList<Highlight> highlight = utteranceWithWords.getHighlight();
                if (highlight != null) {
                    Iterator<Highlight> it = highlight.iterator();
                    while (it.hasNext()) {
                        Highlight next = it.next();
                        next.setStartIndex(next.getStartIndex() + utteranceWithWords2.getText().length());
                        if (utteranceWithWords2.getHighlight() == null) {
                            utteranceWithWords2.setHighlight(new ArrayList<>());
                        }
                        utteranceWithWords2.getHighlight().add(next);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(utteranceWithWords2.getText());
                sb.append(utteranceWithWords.getText());
                utteranceWithWords2.setText(StringBuilderCache.release(sb));
                utteranceWithWords2.setEndTime(utteranceWithWords.getEndTime());
                if (utteranceWithWords.getWords() == null) {
                    utteranceWithWords2.setWords(new ArrayList<>());
                }
                utteranceWithWords2.getWords().addAll(utteranceWithWords.getWords());
                c1372310lhq.c.remove(adapterPosition);
                InterfaceC1372350lhu interfaceC1372350lhu = c1372310lhq.f;
                if (interfaceC1372350lhu != null) {
                    interfaceC1372350lhu.LIZ(utteranceWithWords2);
                }
                InterfaceC1372350lhu interfaceC1372350lhu2 = c1372310lhq.f;
                if (interfaceC1372350lhu2 != null) {
                    interfaceC1372350lhu2.LIZJ(utteranceWithWords);
                }
                RecyclerView recyclerView = c1372310lhq.d;
                if (recyclerView != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0lhs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1372310lhq c1372310lhq2 = c1372310lhq;
                            c1372310lhq2.b = length;
                            c1372310lhq2.LLLLJI(adapterPosition - 1);
                        }
                    });
                }
                c1372310lhq.notifyDataSetChanged();
            }
        }

        @Override // X.C0LJJ
        public final void LIZ(long j, long j2) {
            InterfaceC1372370lhw interfaceC1372370lhw = this.LIZ.e;
            if (interfaceC1372370lhw != null) {
                interfaceC1372370lhw.LIZ(j, j2);
            }
        }

        @Override // X.C0LJJ
        public final void LIZIZ(C545160LJn viewHolder, int i) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            final C1372310lhq c1372310lhq = this.LIZ;
            final int adapterPosition = viewHolder.getAdapterPosition();
            UtteranceWithWords utteranceWithWords = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(c1372310lhq.c, adapterPosition);
            if (utteranceWithWords != null && i > 0 && i < utteranceWithWords.getText().length()) {
                UtteranceWithWords utteranceWithWordsLIZ = C734110SkA.LIZ(utteranceWithWords, i);
                InterfaceC1372350lhu interfaceC1372350lhu = c1372310lhq.f;
                if (interfaceC1372350lhu != null) {
                    interfaceC1372350lhu.LIZ(utteranceWithWords);
                }
                c1372310lhq.c.add(adapterPosition + 1, utteranceWithWordsLIZ);
                InterfaceC1372350lhu interfaceC1372350lhu2 = c1372310lhq.f;
                if (interfaceC1372350lhu2 != null) {
                    interfaceC1372350lhu2.LIZIZ(utteranceWithWords, utteranceWithWordsLIZ);
                }
                RecyclerView recyclerView = c1372310lhq.d;
                if (recyclerView != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0lht
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1372310lhq c1372310lhq2 = c1372310lhq;
                            c1372310lhq2.b = 0;
                            c1372310lhq2.LLLLJI(adapterPosition + 1);
                        }
                    });
                }
                c1372310lhq.notifyDataSetChanged();
            }
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public final void LLLLIL() {
        C545160LJn c545160LJn;
        SubtitleItemEditText subtitleItemEditText;
        WindowInsetsControllerCompat windowInsetsController;
        RecyclerView recyclerView = this.d;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(this.a);
        }
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C545160LJn) && (c545160LJn = (C545160LJn) viewHolderFindViewHolderForAdapterPosition) != null && (subtitleItemEditText = c545160LJn.c) != null && (windowInsetsController = ViewCompat.getWindowInsetsController(subtitleItemEditText)) != null) {
            windowInsetsController.hide(WindowInsetsCompat.Type.ime());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.d = recyclerView;
    }

    public final void LLLLJI(int i) {
        if (this.a != i) {
            InterfaceC1372370lhw interfaceC1372370lhw = this.e;
            if (interfaceC1372370lhw != null) {
                interfaceC1372370lhw.pause();
            }
            final int i2 = this.a;
            this.a = i;
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0lhr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.notifyItemChanged(i2);
                        C1372310lhq c1372310lhq = this.a;
                        c1372310lhq.notifyItemChanged(c1372310lhq.a);
                    }
                });
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d35b0, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C545160LJn(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final C545160LJn holder = (C545160LJn) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        UtteranceWithWords utteranceWithWords = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (utteranceWithWords != null) {
            if (i == this.a) {
                z = true;
            } else {
                z = false;
            }
            holder.getClass();
            holder.c.setData(utteranceWithWords);
            holder.c.setCursorVisible(true);
            holder.c.setTextIsSelectable(true);
            holder.c.setLineSpacing(MathKt__MathJVMKt.roundToInt(AnonymousClass0853.LIZ(12.0f)) * 1.0f, holder.c.getLineSpacingMultiplier());
            ViewGroup.LayoutParams layoutParams = holder.a.getLayoutParams();
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.a, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = holder.c.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.height = -2;
                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(AnonymousClass0853.LIZ(65.0f)));
                marginLayoutParams.rightMargin = marginLayoutParams.getMarginEnd();
                marginLayoutParams.setMarginStart(marginLayoutParams.getMarginEnd());
                marginLayoutParams.leftMargin = marginLayoutParams.getMarginEnd();
                float f = 11;
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.c, marginLayoutParams);
            }
            if (z) {
                holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getContext().getResources(), R.color.white));
                holder.c.requestFocus();
                final SubtitleItemEditText subtitleItemEditText = holder.c;
                Intrinsics.checkNotNullParameter(subtitleItemEditText, "<this>");
                subtitleItemEditText.setFocusable(true);
                subtitleItemEditText.setFocusableInTouchMode(true);
                subtitleItemEditText.requestFocus();
                WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(subtitleItemEditText);
                if (windowInsetsController != null && windowInsetsController.LIZ.LIZ() != 0) {
                    WindowInsetsControllerCompat windowInsetsController2 = ViewCompat.getWindowInsetsController(subtitleItemEditText);
                    if (windowInsetsController2 != null) {
                        windowInsetsController2.show(WindowInsetsCompat.Type.ime());
                    }
                } else {
                    TimonTransmit.android_view_View_postDelayed(subtitleItemEditText, new Runnable() { // from class: X.0lhn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object systemService = subtitleItemEditText.getContext().getSystemService("input_method");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                            ((InputMethodManager) systemService).showSoftInput(subtitleItemEditText, 0);
                        }
                    }, 300L);
                }
                if (StringExtKt.isNotNullOrEmpty(utteranceWithWords.getText())) {
                    holder.d.setVisibility(0);
                }
                int i2 = holder.e.b;
                if (i2 >= 0 && i2 <= utteranceWithWords.getText().length()) {
                    holder.c.setSelection(holder.e.b);
                } else {
                    holder.c.setSelection(utteranceWithWords.getText().length());
                }
                holder.e.b = -1;
                holder.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#303030"));
            } else {
                holder.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F1F1F"));
                holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getContext().getResources(), R.color.__res_0x7f061bec));
                holder.c.clearFocus();
                holder.d.setVisibility(8);
            }
            SubtitleItemEditText subtitleItemEditText2 = holder.c;
            final C1372310lhq c1372310lhq = holder.e;
            subtitleItemEditText2.setTextChangeListener(new InterfaceC1372360lhv() { // from class: X.0lhp
                @Override // X.InterfaceC1372360lhv
                public final void LIZIZ(int i3) {
                    C545160LJn c545160LJn = holder;
                    c545160LJn.b.LIZIZ(c545160LJn, i3);
                }

                @Override // X.InterfaceC1372360lhv
                public final void LIZ(UtteranceWithWords line) {
                    Intrinsics.checkNotNullParameter(line, "line");
                    InterfaceC1372350lhu interfaceC1372350lhu = this.LIZ.f;
                    if (interfaceC1372350lhu != null) {
                        interfaceC1372350lhu.LIZ(line);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS49S0100000_12(holder, 62));
            holder.c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0LJI
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z2) {
                    if (z2) {
                        C545160LJn c545160LJn = holder;
                        c545160LJn.b.LIZLLL(c545160LJn);
                    }
                }
            });
            holder.c.setEnableSplit(true);
            holder.c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0LJK
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                    if (i3 == 4 || i3 == 6 || (keyEvent != null && keyEvent.getKeyCode() == 66 && keyEvent.getAction() == 0)) {
                        C545160LJn c545160LJn = holder;
                        c545160LJn.b.LIZIZ(c545160LJn, c545160LJn.c.getSelectionEnd());
                        return true;
                    }
                    return false;
                }
            });
            holder.c.setOnKeyListener(new View.OnKeyListener() { // from class: X.0LJm
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    boolean zBooleanValue = ((Boolean) FixTemplateSubtitleBug.LIZ.getValue()).booleanValue();
                    if (holder.c.getSelectionStart() == 0 && i3 == 67 && keyEvent.getAction() == zBooleanValue) {
                        C545160LJn c545160LJn = holder;
                        c545160LJn.b.LIZJ(c545160LJn);
                        return true;
                    }
                    return false;
                }
            });
            ImageView imageView = holder.d;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS13S0300000_12(imageView, holder, utteranceWithWords, 6));
        }
    }
}
