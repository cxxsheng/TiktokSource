package X;

import Y.ACListenerS14S0300000_13;
import Y.AComparatorS66S0000000_12;
import Y.ATListenerS446S0200000_17;
import android.app.Activity;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0S6A, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S6A extends RecyclerView.Adapter<C0S6G> {
    public ArrayList<UtteranceWithWords> a;
    public ArrayList<UtteranceWithWords> b;
    public int c;
    public final C719170S2u d;
    public final InterfaceC717640Ryh e;
    public final Function3<UtteranceWithWords, UtteranceWithWords, Boolean, Unit> f;
    public final Function1<EditText, Unit> g;
    public View h;
    public final ArrayList<UtteranceWithWords> i;
    public final ArrayList<UtteranceWithWords> j;
    public RecyclerView k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final Activity f2144m;
    public Pair<Integer, Integer> n;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final int LLLLIL() {
        int i = this.c;
        if (i == -1) {
            return this.a.get(0).getStartTime();
        }
        return this.a.get(i).getStartTime();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.f2144m), R.layout.__res_0x7f0d35af, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        return new C0S6G(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final C0S6G holder = (C0S6G) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a.setVisibility(0);
        holder.a.setSingleLine(false);
        holder.a.setLineSpacing(MathKt__MathJVMKt.roundToInt(AnonymousClass0853.LIZ(12.0f)) * 1.0f, holder.a.getLineSpacingMultiplier());
        ViewGroup.LayoutParams layoutParams = holder.a.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.height = -2;
            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(AnonymousClass0853.LIZ(65.0f)));
            marginLayoutParams.rightMargin = marginLayoutParams.getMarginEnd();
            marginLayoutParams.setMarginStart(marginLayoutParams.getMarginEnd());
            marginLayoutParams.leftMargin = marginLayoutParams.getMarginEnd();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(12.0f);
            marginLayoutParams.topMargin = iRoundToInt;
            marginLayoutParams.bottomMargin = iRoundToInt;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.a, marginLayoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        layoutParams2.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, layoutParams2);
        String text = this.a.get(i).getText();
        holder.a.setText(text);
        Pair<Integer, Integer> pair = this.n;
        if (pair != null) {
            int iIntValue = pair.getFirst().intValue();
            final int iIntValue2 = pair.getSecond().intValue();
            if (i == iIntValue && iIntValue2 < text.length()) {
                TimonTransmit.android_view_View_post(holder.a, new Runnable() { // from class: X.0S6J
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        holder.a.setSelection(iIntValue2);
                    }
                });
                this.n = null;
            }
        }
        holder.a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0S6D
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                RecyclerView.LayoutManager layoutManager;
                if (z) {
                    this.g.invoke(holder.a);
                    int adapterPosition = holder.getAdapterPosition();
                    C0S6A c0s6a = this;
                    int i2 = c0s6a.c;
                    Object layoutManager2 = null;
                    if (adapterPosition != i2) {
                        RecyclerView recyclerView = c0s6a.k;
                        if (recyclerView != null) {
                            layoutManager2 = recyclerView.findViewHolderForAdapterPosition(i2);
                        }
                        if (layoutManager2 instanceof C0S6G) {
                            ((C0S6G) layoutManager2).a.requestFocus();
                            return;
                        }
                        return;
                    }
                    RecyclerView recyclerView2 = c0s6a.k;
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof LinearLayoutManager) {
                        RecyclerView recyclerView3 = c0s6a.k;
                        if (recyclerView3 != null) {
                            layoutManager2 = recyclerView3.getLayoutManager();
                        }
                        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(i2, (int) UIUtils.dip2Px(c0s6a.f2144m, 100.0f));
                    }
                    holder.a.setTextIsSelectable(true);
                    holder.a.setCursorVisible(true);
                    EditText editText = holder.a;
                    editText.setSelection(editText.getText().length());
                    holder.b.setVisibility(0);
                    holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f2144m.getResources(), R.color.white));
                    holder.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0fffffff"));
                    return;
                }
                holder.b.setVisibility(4);
                holder.itemView.setBackgroundResource(0);
                holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f2144m.getResources(), R.color.__res_0x7f061bec));
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.a, new ATListenerS446S0200000_17(holder, this, 1));
        if (holder.getAdapterPosition() != this.c) {
            holder.b.setVisibility(4);
            holder.itemView.setBackgroundResource(0);
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f2144m.getResources(), R.color.__res_0x7f061bec));
            holder.a.clearFocus();
        } else {
            holder.a.requestFocus();
            this.g.invoke(holder.a);
        }
        UtteranceWithWords utteranceWithWords = this.a.get(holder.getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(utteranceWithWords, "get(...)");
        final UtteranceWithWords utteranceWithWords2 = utteranceWithWords;
        final UtteranceWithWords utteranceWithWords3 = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(this.a, holder.getAdapterPosition() - 1);
        ImageView imageView = holder.b;
        if (imageView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new ViewOnTouchListenerC959503iI(imageView, 0.75f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, new ACListenerS14S0300000_13(utteranceWithWords2, this, utteranceWithWords3, 27));
        holder.a.addTextChangedListener(new TextWatcher() { // from class: X.0S64
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable == null) {
                    return;
                }
                if (TextUtils.isEmpty(editable.toString())) {
                    this.a.get(holder.getAdapterPosition()).setText("");
                    if (C716170RwK.LIZ()) {
                        String stickerUUID = this.a.get(holder.getAdapterPosition()).getStickerUUID();
                        if (stickerUUID == null || stickerUUID.length() == 0) {
                            InterfaceC717640Ryh interfaceC717640Ryh = this.e;
                            C715290Ruu c715290RuuLIZLLL = C715290Ruu.LIZLLL(r0.a.get(holder.getAdapterPosition()).getStartTime() + 30);
                            Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL, "unskippableSeekTo(...)");
                            interfaceC717640Ryh.LIZIZ(c715290RuuLIZLLL);
                        }
                        C0S6A c0s6a = this;
                        Function1<UtteranceWithWords, Unit> function1 = c0s6a.d.LJJJJLL;
                        UtteranceWithWords utteranceWithWords4 = c0s6a.a.get(holder.getAdapterPosition());
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords4, "get(...)");
                        function1.invoke(utteranceWithWords4);
                    }
                    C0S6A c0s6a2 = this;
                    int iIndexOf = c0s6a2.b.indexOf(c0s6a2.a.get(holder.getAdapterPosition()));
                    if (iIndexOf > 0) {
                        C0S6A c0s6a3 = this;
                        c0s6a3.i.add(c0s6a3.b.get(iIndexOf));
                        int i2 = iIndexOf + 1;
                        if (i2 < this.b.size()) {
                            C0S6A c0s6a4 = this;
                            c0s6a4.i.add(c0s6a4.b.get(i2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (holder.getAdapterPosition() == -1) {
                    return;
                }
                this.a.get(holder.getAdapterPosition()).setText(holder.a.getText().toString());
                if (C716170RwK.LIZ() && this.d.LJJLI.invoke().booleanValue()) {
                    String stickerUUID2 = this.a.get(holder.getAdapterPosition()).getStickerUUID();
                    if ((stickerUUID2 == null || stickerUUID2.length() == 0) && utteranceWithWords3 != null) {
                        InterfaceC717640Ryh interfaceC717640Ryh2 = this.e;
                        C715290Ruu c715290RuuLIZLLL2 = C715290Ruu.LIZLLL(r0.a.get(holder.getAdapterPosition()).getStartTime() + 30);
                        Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL2, "unskippableSeekTo(...)");
                        interfaceC717640Ryh2.LIZIZ(c715290RuuLIZLLL2);
                        utteranceWithWords3.setEndTime(this.a.get(holder.getAdapterPosition()).getStartTime());
                        this.d.LJJJJLL.invoke(utteranceWithWords3);
                    }
                    C0S6A c0s6a5 = this;
                    Function1<UtteranceWithWords, Unit> function12 = c0s6a5.d.LJJJJLL;
                    UtteranceWithWords utteranceWithWords5 = c0s6a5.a.get(holder.getAdapterPosition());
                    Intrinsics.checkNotNullExpressionValue(utteranceWithWords5, "get(...)");
                    function12.invoke(utteranceWithWords5);
                }
                C0S6A c0s6a6 = this;
                int iIndexOf2 = c0s6a6.b.indexOf(c0s6a6.a.get(holder.getAdapterPosition()));
                C0S6A c0s6a7 = this;
                c0s6a7.i.remove(c0s6a7.b.get(iIndexOf2));
                int i3 = iIndexOf2 + 1;
                if (i3 >= this.b.size()) {
                    return;
                }
                C0S6A c0s6a8 = this;
                c0s6a8.i.remove(c0s6a8.b.get(i3));
            }
        });
        holder.a.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0S65
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                if (i2 != 4 && i2 != 6 && (keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0)) {
                    return false;
                }
                C0S6A c0s6a = this;
                Intrinsics.checkNotNull(textView);
                UtteranceWithWords utteranceWithWords4 = utteranceWithWords2;
                C0S6G c0s6g = holder;
                c0s6a.getClass();
                int selectionStart = textView.getSelectionStart();
                int length = utteranceWithWords4.getText().length();
                if (selectionStart == length) {
                    if (utteranceWithWords4.getText().length() != 0) {
                        if (c0s6g.getAdapterPosition() + 1 >= c0s6a.a.size()) {
                            return false;
                        }
                        int startTime = c0s6a.a.get(c0s6g.getAdapterPosition() + 1).getStartTime();
                        ArrayList<UtteranceWithWords> arrayList = c0s6a.j;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<UtteranceWithWords> it = arrayList.iterator();
                        while (it.hasNext()) {
                            UtteranceWithWords next = it.next();
                            UtteranceWithWords utteranceWithWords5 = next;
                            if (utteranceWithWords5.getStartTime() > utteranceWithWords4.getEndTime() && utteranceWithWords5.getEndTime() < startTime) {
                                arrayList2.add(next);
                            }
                        }
                        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS66S0000000_12(23));
                        int endTime = ((utteranceWithWords4.getEndTime() - utteranceWithWords4.getStartTime()) / 2) + utteranceWithWords4.getStartTime();
                        int endTime2 = utteranceWithWords4.getEndTime();
                        utteranceWithWords4.setEndTime(endTime);
                        if (!listSortedWith.isEmpty()) {
                            endTime = ((UtteranceWithWords) CollectionsKt___CollectionsKt.first(listSortedWith)).getStartTime();
                            endTime2 = ((UtteranceWithWords) CollectionsKt___CollectionsKt.last(listSortedWith)).getEndTime();
                        }
                        UtteranceWithWords utteranceWithWords6 = new UtteranceWithWords(endTime, endTime2, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString());
                        c0s6a.a.add(c0s6g.getAdapterPosition() + 1, utteranceWithWords6);
                        int iIndexOf = c0s6a.b.indexOf(utteranceWithWords4);
                        c0s6a.b.add(iIndexOf + 1, new UtteranceWithWords(utteranceWithWords4.getEndTime() + 1, utteranceWithWords4.getEndTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
                        c0s6a.b.add(iIndexOf + 2, utteranceWithWords6);
                        c0s6a.c = c0s6g.getAdapterPosition() + 1;
                        c0s6a.d.LJJIL.invoke(c0s6a.l);
                        c0s6a.notifyDataSetChanged();
                        return false;
                    }
                } else if (selectionStart != 0) {
                    if (1 <= selectionStart && selectionStart < length) {
                        String strSubstring = utteranceWithWords4.getText().substring(selectionStart, length);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        int endTime3 = utteranceWithWords4.getEndTime();
                        String strSubstring2 = utteranceWithWords4.getText().substring(0, selectionStart);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        utteranceWithWords4.setText(strSubstring2);
                        utteranceWithWords4.setEndTime(utteranceWithWords4.getStartTime() + (((utteranceWithWords4.getEndTime() - utteranceWithWords4.getStartTime()) * utteranceWithWords4.getText().length()) / length));
                        UtteranceWithWords utteranceWithWords7 = new UtteranceWithWords(utteranceWithWords4.getEndTime() + 1, endTime3, strSubstring);
                        c0s6a.a.add(c0s6g.getAdapterPosition() + 1, utteranceWithWords7);
                        int iIndexOf2 = c0s6a.b.indexOf(utteranceWithWords4);
                        c0s6a.b.add(iIndexOf2 + 1, new UtteranceWithWords(utteranceWithWords4.getEndTime() + 1, utteranceWithWords4.getEndTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
                        c0s6a.b.add(iIndexOf2 + 2, utteranceWithWords7);
                        c0s6a.c = c0s6g.getAdapterPosition() + 1;
                        c0s6a.d.LJJIL.invoke(c0s6a.l);
                        c0s6a.notifyDataSetChanged();
                        if (C716170RwK.LIZ()) {
                            c0s6a.f.invoke(utteranceWithWords7, utteranceWithWords4, Boolean.FALSE);
                            return false;
                        }
                        return false;
                    }
                    if (c0s6g.getAdapterPosition() + 1 >= c0s6a.a.size()) {
                        return false;
                    }
                    c0s6a.c = c0s6g.getAdapterPosition() + 1;
                    return false;
                }
                return true;
            }
        });
        holder.a.setOnKeyListener(new View.OnKeyListener() { // from class: X.0S66
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (i2 != 67 || keyEvent.getAction() != 0) {
                    return false;
                }
                C0S6A c0s6a = this;
                C0S6G c0s6g = holder;
                EditText editText = c0s6g.a;
                c0s6a.getClass();
                int adapterPosition = c0s6g.getAdapterPosition();
                if (adapterPosition < 1 || editText.getSelectionStart() != 0) {
                    return false;
                }
                int i3 = adapterPosition - 1;
                UtteranceWithWords utteranceWithWords4 = c0s6a.a.get(i3);
                Intrinsics.checkNotNullExpressionValue(utteranceWithWords4, "get(...)");
                UtteranceWithWords utteranceWithWords5 = utteranceWithWords4;
                UtteranceWithWords utteranceWithWords6 = c0s6a.a.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(utteranceWithWords6, "get(...)");
                UtteranceWithWords utteranceWithWords7 = utteranceWithWords6;
                c0s6a.n = TuplesKt.to(Integer.valueOf(i3), Integer.valueOf(utteranceWithWords5.getText().length()));
                utteranceWithWords5.setEndTime(utteranceWithWords7.getEndTime());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(utteranceWithWords5.getText());
                sb.append((Object) editText.getText());
                utteranceWithWords5.setText(StringBuilderCache.release(sb));
                ArrayList<Utterance> arrayList = new ArrayList<>(utteranceWithWords5.getWords());
                arrayList.addAll(utteranceWithWords7.getWords());
                utteranceWithWords5.setWords(arrayList);
                c0s6a.a.remove(utteranceWithWords7);
                c0s6a.c = i3;
                c0s6a.i.add(utteranceWithWords7);
                c0s6a.j.add(utteranceWithWords7);
                c0s6a.d.LJJIJLIJ.invoke(c0s6a.l);
                c0s6a.notifyDataSetChanged();
                return true;
            }
        });
    }

    public C0S6A(FragmentActivity activity, ArrayList list, ArrayList result, C719170S2u uiActions, InterfaceC717640Ryh subtitlePlayStatusApi, Function3 playRange, Function1 showKeyBoard) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(uiActions, "uiActions");
        Intrinsics.checkNotNullParameter(subtitlePlayStatusApi, "subtitlePlayStatusApi");
        Intrinsics.checkNotNullParameter(playRange, "playRange");
        Intrinsics.checkNotNullParameter(showKeyBoard, "showKeyBoard");
        this.a = list;
        this.b = result;
        this.c = 0;
        this.d = uiActions;
        this.e = subtitlePlayStatusApi;
        this.f = playRange;
        this.g = showKeyBoard;
        this.i = new ArrayList<>();
        this.j = new ArrayList<>();
        this.l = "";
        this.f2144m = activity;
    }
}
