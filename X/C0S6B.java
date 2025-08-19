package X;

import X.C0S1H;
import X.C0S6B;
import X.C0XNL;
import X.C715310Ruw;
import Y.AComparatorS66S0000000_12;
import Y.ATListenerS446S0200000_17;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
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
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0S6B, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S6B extends RecyclerView.Adapter<C0S6H> {
    public ArrayList<UtteranceWithWords> a;
    public ArrayList<UtteranceWithWords> b;
    public int c;
    public final VideoPublishEditModel d;
    public final Function1<EditText, Unit> e;
    public View f;
    public final ArrayList<UtteranceWithWords> g;
    public final ArrayList<UtteranceWithWords> h;
    public RecyclerView i;
    public String j;
    public final FragmentActivity k;
    public final C0S1H l;

    /* renamed from: m, reason: collision with root package name */
    public Pair<Integer, Integer> f2145m;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.k), R.layout.__res_0x7f0d35af, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        return new C0S6H(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final C0S6H holder = (C0S6H) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a.setVisibility(0);
        holder.a.setSingleLine(false);
        holder.a.setLineSpacing(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2.0f, holder.a.getLineSpacingMultiplier());
        ViewGroup.LayoutParams layoutParams = holder.a.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.height = -2;
            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 65.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            marginLayoutParams.rightMargin = marginLayoutParams.getMarginEnd();
            marginLayoutParams.setMarginStart(marginLayoutParams.getMarginEnd());
            marginLayoutParams.leftMargin = marginLayoutParams.getMarginEnd();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.topMargin = iRoundToInt;
            marginLayoutParams.bottomMargin = iRoundToInt;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.a, marginLayoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        layoutParams2.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, layoutParams2);
        String text = this.a.get(i).getText();
        holder.a.setText(text);
        Pair<Integer, Integer> pair = this.f2145m;
        if (pair != null) {
            int iIntValue = pair.getFirst().intValue();
            final int iIntValue2 = pair.getSecond().intValue();
            if (i == iIntValue && iIntValue2 < text.length()) {
                TimonTransmit.android_view_View_post(holder.a, new Runnable() { // from class: X.0S6K
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        holder.a.setSelection(iIntValue2);
                    }
                });
                this.f2145m = null;
            }
        }
        holder.a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0S6E
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                RecyclerView.LayoutManager layoutManager;
                if (z) {
                    this.e.invoke(holder.a);
                    int adapterPosition = holder.getAdapterPosition();
                    C0S6B c0s6b = this;
                    int i2 = c0s6b.c;
                    Object layoutManager2 = null;
                    if (adapterPosition != i2) {
                        RecyclerView recyclerView = c0s6b.i;
                        if (recyclerView != null) {
                            layoutManager2 = recyclerView.findViewHolderForAdapterPosition(i2);
                        }
                        if (layoutManager2 instanceof C0S6H) {
                            ((C0S6H) layoutManager2).a.requestFocus();
                            return;
                        }
                        return;
                    }
                    RecyclerView recyclerView2 = c0s6b.i;
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof LinearLayoutManager) {
                        RecyclerView recyclerView3 = c0s6b.i;
                        if (recyclerView3 != null) {
                            layoutManager2 = recyclerView3.getLayoutManager();
                        }
                        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(i2, (int) UIUtils.dip2Px(c0s6b.k, 100.0f));
                    }
                    holder.a.setTextIsSelectable(true);
                    holder.a.setCursorVisible(true);
                    EditText editText = holder.a;
                    editText.setSelection(editText.getText().length());
                    holder.b.setVisibility(0);
                    holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.k.getResources(), R.color.white));
                    holder.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0fffffff"));
                    return;
                }
                holder.b.setVisibility(4);
                holder.itemView.setBackgroundResource(0);
                holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.k.getResources(), R.color.__res_0x7f061bec));
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.a, new ATListenerS446S0200000_17(holder, this, 0));
        if (holder.getAdapterPosition() != this.c) {
            holder.b.setVisibility(4);
            holder.itemView.setBackgroundResource(0);
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.k.getResources(), R.color.__res_0x7f061bec));
            holder.a.clearFocus();
        } else {
            holder.a.requestFocus();
            this.e.invoke(holder.a);
        }
        UtteranceWithWords utteranceWithWords = this.a.get(holder.getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(utteranceWithWords, "get(...)");
        final UtteranceWithWords utteranceWithWords2 = utteranceWithWords;
        ImageView imageView = holder.b;
        if (imageView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new ViewOnTouchListenerC959503iI(imageView, 0.75f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleEditAdapter$onBindViewHolder$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, SubtitleEditAdapter$onBindViewHolder$6.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(SubtitleEditAdapter$onBindViewHolder$6 subtitleEditAdapter$onBindViewHolder$6, View view) {
                String simpleName;
                C0S1H c0s1h = subtitleEditAdapter$onBindViewHolder$6.a.l;
                if (c0s1h != null) {
                    C715310Ruw.LIZLLL("", c0s1h, new ALambdaS901S0100000_17(utteranceWithWords2, 186));
                }
                C0S6B c0s6b = subtitleEditAdapter$onBindViewHolder$6.a;
                c0s6b.getClass();
                CreativeMonitorExperiment.LJII("preview_subtitle", new ALambdaS900S0100000_16(c0s6b, 662));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(subtitleEditAdapter$onBindViewHolder$6.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.SubtitleEditAdapter$onBindViewHolder$6", "com_ss_android_ugc_aweme_shortvideo_subtitle_SubtitleEditAdapter$onBindViewHolder$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        holder.a.addTextChangedListener(new TextWatcher() { // from class: X.0S69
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
                    C0S6B c0s6b = this;
                    int iIndexOf = c0s6b.b.indexOf(c0s6b.a.get(holder.getAdapterPosition()));
                    if (iIndexOf == -1) {
                        return;
                    }
                    C0S6B c0s6b2 = this;
                    c0s6b2.g.add(c0s6b2.b.get(iIndexOf));
                    int i2 = iIndexOf + 1;
                    if (i2 < this.b.size()) {
                        C0S6B c0s6b3 = this;
                        c0s6b3.g.add(c0s6b3.b.get(i2));
                        return;
                    }
                    return;
                }
                if (holder.getAdapterPosition() != -1) {
                    this.a.get(holder.getAdapterPosition()).setText(holder.a.getText().toString());
                    C0S6B c0s6b4 = this;
                    int iIndexOf2 = c0s6b4.b.indexOf(c0s6b4.a.get(holder.getAdapterPosition()));
                    if (iIndexOf2 != -1) {
                        C0S6B c0s6b5 = this;
                        c0s6b5.g.remove(c0s6b5.b.get(iIndexOf2));
                    }
                    int i3 = iIndexOf2 + 1;
                    if (i3 < this.b.size()) {
                        C0S6B c0s6b6 = this;
                        c0s6b6.g.remove(c0s6b6.b.get(i3));
                    }
                }
            }
        });
        holder.a.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0S67
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                int endTime;
                if (i2 != 4 && i2 != 6 && (keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0)) {
                    return false;
                }
                C0S6B c0s6b = this.a;
                Intrinsics.checkNotNull(textView);
                UtteranceWithWords utteranceWithWords3 = utteranceWithWords2;
                C0S6H c0s6h = holder;
                c0s6b.getClass();
                int selectionStart = textView.getSelectionStart();
                int length = utteranceWithWords3.getText().length();
                if (selectionStart == length) {
                    if (utteranceWithWords3.getText().length() != 0) {
                        if (c0s6h.getAdapterPosition() + 1 < c0s6b.a.size()) {
                            endTime = c0s6b.a.get(c0s6h.getAdapterPosition() + 1).getStartTime();
                        } else {
                            endTime = utteranceWithWords3.getEndTime();
                        }
                        ArrayList<UtteranceWithWords> arrayList = c0s6b.h;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<UtteranceWithWords> it = arrayList.iterator();
                        while (it.hasNext()) {
                            UtteranceWithWords next = it.next();
                            UtteranceWithWords utteranceWithWords4 = next;
                            if (utteranceWithWords4.getStartTime() > utteranceWithWords3.getEndTime() && utteranceWithWords4.getEndTime() < endTime) {
                                arrayList2.add(next);
                            }
                        }
                        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS66S0000000_12(16));
                        int endTime2 = ((utteranceWithWords3.getEndTime() - utteranceWithWords3.getStartTime()) / 2) + utteranceWithWords3.getStartTime();
                        int endTime3 = utteranceWithWords3.getEndTime();
                        utteranceWithWords3.setEndTime(endTime2);
                        if (!listSortedWith.isEmpty()) {
                            endTime2 = ((UtteranceWithWords) CollectionsKt___CollectionsKt.first(listSortedWith)).getStartTime();
                            endTime3 = ((UtteranceWithWords) CollectionsKt___CollectionsKt.last(listSortedWith)).getEndTime();
                        }
                        UtteranceWithWords utteranceWithWords5 = new UtteranceWithWords(endTime2, endTime3, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString());
                        c0s6b.a.add(c0s6h.getAdapterPosition() + 1, utteranceWithWords5);
                        int iIndexOf = c0s6b.b.indexOf(utteranceWithWords3);
                        c0s6b.b.add(iIndexOf + 1, new UtteranceWithWords(utteranceWithWords3.getEndTime() + 1, utteranceWithWords3.getEndTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
                        c0s6b.b.add(iIndexOf + 2, utteranceWithWords5);
                        c0s6b.c = c0s6h.getAdapterPosition() + 1;
                        CreativeMonitorExperiment.LJII("change_subtitle_index", new ALambdaS900S0100000_16(c0s6b, 662));
                        c0s6b.notifyDataSetChanged();
                        return false;
                    }
                } else if (selectionStart != 0) {
                    if (1 <= selectionStart && selectionStart < length) {
                        String strSubstring = utteranceWithWords3.getText().substring(selectionStart, length);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        int endTime4 = utteranceWithWords3.getEndTime();
                        String strSubstring2 = utteranceWithWords3.getText().substring(0, selectionStart);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        utteranceWithWords3.setText(strSubstring2);
                        utteranceWithWords3.setEndTime(utteranceWithWords3.getStartTime() + (((utteranceWithWords3.getEndTime() - utteranceWithWords3.getStartTime()) * utteranceWithWords3.getText().length()) / length));
                        UtteranceWithWords utteranceWithWords6 = new UtteranceWithWords(utteranceWithWords3.getEndTime() + 1, endTime4, strSubstring);
                        c0s6b.a.add(c0s6h.getAdapterPosition() + 1, utteranceWithWords6);
                        int iIndexOf2 = c0s6b.b.indexOf(utteranceWithWords3);
                        c0s6b.b.add(iIndexOf2 + 1, new UtteranceWithWords(utteranceWithWords3.getEndTime() + 1, utteranceWithWords3.getEndTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
                        c0s6b.b.add(iIndexOf2 + 2, utteranceWithWords6);
                        c0s6b.c = c0s6h.getAdapterPosition() + 1;
                        CreativeMonitorExperiment.LJII("change_subtitle_index", new ALambdaS900S0100000_16(c0s6b, 662));
                        c0s6b.notifyDataSetChanged();
                        return false;
                    }
                    if (c0s6h.getAdapterPosition() + 1 < c0s6b.a.size()) {
                        c0s6b.c = c0s6h.getAdapterPosition() + 1;
                        return false;
                    }
                    return false;
                }
                return true;
            }
        });
        holder.a.setOnKeyListener(new View.OnKeyListener() { // from class: X.0S68
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (i2 == 67 && keyEvent.getAction() == 0) {
                    C0S6B c0s6b = this;
                    C0S6H c0s6h = holder;
                    EditText editText = c0s6h.a;
                    c0s6b.getClass();
                    int adapterPosition = c0s6h.getAdapterPosition();
                    if (adapterPosition >= 1 && editText.getSelectionStart() == 0) {
                        int i3 = adapterPosition - 1;
                        UtteranceWithWords utteranceWithWords3 = c0s6b.a.get(i3);
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords3, "get(...)");
                        UtteranceWithWords utteranceWithWords4 = utteranceWithWords3;
                        UtteranceWithWords utteranceWithWords5 = c0s6b.a.get(adapterPosition);
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords5, "get(...)");
                        UtteranceWithWords utteranceWithWords6 = utteranceWithWords5;
                        c0s6b.f2145m = TuplesKt.to(Integer.valueOf(i3), Integer.valueOf(utteranceWithWords4.getText().length()));
                        utteranceWithWords4.setEndTime(utteranceWithWords6.getEndTime());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(utteranceWithWords4.getText());
                        sb.append((Object) editText.getText());
                        utteranceWithWords4.setText(StringBuilderCache.release(sb));
                        ArrayList<Utterance> arrayList = new ArrayList<>(utteranceWithWords4.getWords());
                        arrayList.addAll(utteranceWithWords6.getWords());
                        utteranceWithWords4.setWords(arrayList);
                        c0s6b.a.remove(utteranceWithWords6);
                        c0s6b.c = i3;
                        c0s6b.g.add(utteranceWithWords6);
                        c0s6b.h.add(utteranceWithWords6);
                        CreativeMonitorExperiment.LJII("cancel_subtitle_index", new ALambdaS900S0100000_16(c0s6b, 662));
                        c0s6b.notifyDataSetChanged();
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
    }

    public C0S6B(FragmentActivity activity, ArrayList list, ArrayList result, VideoPublishEditModel mModel, InterfaceC716520Rwt editPreviewApi, Function1 showKeyBoard) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        Intrinsics.checkNotNullParameter(showKeyBoard, "showKeyBoard");
        this.a = list;
        this.b = result;
        this.c = 0;
        this.d = mModel;
        this.e = showKeyBoard;
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.j = "";
        this.k = activity;
        this.l = (C0S1H) editPreviewApi.Ll().getValue();
    }
}
