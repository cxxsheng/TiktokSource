package X;

import Y.AObserverS275S0100000_49;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.IMMarkDownMsgTextView;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import com.ss.android.ugc.aweme.im.widget.TextSelectableConfig;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ep4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297151Ep4 {
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0MZX] */
    public static final void LIZ(final IMMarkDownMsgTextView iMMarkDownMsgTextView, Message message, final InterfaceC581950MlK holderContext, final boolean z) {
        String string;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> hideSelectionLiveData;
        Intrinsics.checkNotNullParameter(iMMarkDownMsgTextView, "<this>");
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        if (message == null) {
            return;
        }
        final boolean zIsSelf = message.isSelf();
        final ?? r4 = new InterfaceC2297201Ep9() { // from class: X.0MZX
            @Override // X.InterfaceC2297201Ep9
            public final void LIZJ(CharSequence str) {
                Intrinsics.checkNotNullParameter(str, "str");
                CellInteract cellInteractLIZ = holderContext.LIZ();
                if (cellInteractLIZ != null) {
                    cellInteractLIZ.LJJIIZ();
                }
            }

            @Override // X.InterfaceC2297201Ep9
            public final void LIZ(CharSequence str) {
                CellInteract cellInteractLIZ;
                Intrinsics.checkNotNullParameter(str, "str");
                View contentView = holderContext.getContentView();
                if (contentView != null && (cellInteractLIZ = holderContext.LIZ()) != null) {
                    C0MZQ c0mzq = new C0MZQ();
                    c0mzq.LIZ = str.toString();
                    cellInteractLIZ.LJJJLZIJ(contentView, c0mzq);
                }
            }

            @Override // X.InterfaceC2297201Ep9
            public final void LIZIZ(int i, int i2, CharSequence charSequence) {
                CellInteract cellInteractLIZ;
                int i3 = i2 - i;
                if ((charSequence != null && charSequence.length() == i3) || (cellInteractLIZ = holderContext.LIZ()) == null) {
                    return;
                }
                cellInteractLIZ.LJJIIZ();
            }
        };
        if (iMMarkDownMsgTextView.d == null) {
            iMMarkDownMsgTextView.d = SelectableTextViewModel.Companion.getFromView(iMMarkDownMsgTextView);
            Context context = iMMarkDownMsgTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iMMarkDownMsgTextView.e = (C0MLN) InjectionViewModelKt.LIZIZ(context, "long_click_data_provider");
            Activity activity = ViewUtils.getActivity(iMMarkDownMsgTextView);
            if (activity instanceof FragmentActivity) {
                C579310Mh4.LIZJ().getClass();
                LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(activity);
                SelectableTextViewModel selectableTextViewModel = iMMarkDownMsgTextView.d;
                if (selectableTextViewModel != null && (hideSelectionLiveData = selectableTextViewModel.getHideSelectionLiveData()) != null) {
                    hideSelectionLiveData.observe(lifecycleOwnerLIZLLL, new AObserverS275S0100000_49(iMMarkDownMsgTextView, 13));
                }
                SelectableTextViewModel selectableTextViewModel2 = iMMarkDownMsgTextView.d;
                if (selectableTextViewModel2 != null && (mutableLiveData = selectableTextViewModel2.b) != null) {
                    mutableLiveData.observe(lifecycleOwnerLIZLLL, new C872303Mg(new ALambdaS933S0100000_49(iMMarkDownMsgTextView, 163)));
                }
            }
        }
        SelectableTextViewModel selectableTextViewModel3 = iMMarkDownMsgTextView.d;
        if (selectableTextViewModel3 != null && !selectableTextViewModel3.c) {
            selectableTextViewModel3.c = true;
            iMMarkDownMsgTextView.b.setSelectListener(new Selector.OnSelectListener() { // from class: X.1Ep7
                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void LIZLLL() {
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void onSelectCancel() {
                    SelectableTextViewModel selectableTextViewModel4 = iMMarkDownMsgTextView.d;
                    if (selectableTextViewModel4 != null) {
                        selectableTextViewModel4.hideSelection();
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void LIZ(CharSequence charSequence) {
                    InterfaceC2297201Ep9 interfaceC2297201Ep9 = r4;
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    interfaceC2297201Ep9.LIZ(charSequence);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void LIZJ(int i, int i2, CharSequence charSequence) {
                    r4.LIZIZ(i, i2, charSequence);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void LIZIZ(int i, int i2, CharSequence charSequence, int i3, int i4) {
                    CharSequence charSequenceSubSequence;
                    int i5 = i2 - i;
                    if (charSequence != null) {
                        if (charSequence.length() != i5) {
                            charSequenceSubSequence = charSequence.subSequence(i, i2);
                        } else {
                            return;
                        }
                    } else {
                        charSequenceSubSequence = null;
                    }
                    String strValueOf = String.valueOf(charSequenceSubSequence);
                    r4.LIZJ(strValueOf);
                    iMMarkDownMsgTextView.LIZ(i3, i4, strValueOf, zIsSelf);
                }
            });
            if (iMMarkDownMsgTextView.f == null) {
                TextSelectHelper.Builder builder = new TextSelectHelper.Builder(iMMarkDownMsgTextView.c);
                builder.setCursorHandleSize(TextSelectableConfig.getCursorHandleSize());
                Context context2 = iMMarkDownMsgTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                builder.setCursorHandleColor(TextSelectableConfig.getCursorHandleColor(context2));
                Context context3 = iMMarkDownMsgTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                builder.setSelectedColor(TextSelectableConfig.getSelectedTextBgColor(context3, zIsSelf));
                TextSelectHelper textSelectHelperApply = builder.apply();
                iMMarkDownMsgTextView.f = textSelectHelperApply;
                if (textSelectHelperApply != null) {
                    textSelectHelperApply.LJIIJJI = iMMarkDownMsgTextView;
                    textSelectHelperApply.setSelectListener(new TextSelectHelper.OnSelectListener() { // from class: X.1Ep5
                        @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.OnSelectListener
                        public final void onSelectCancel() {
                            SelectableTextViewModel selectableTextViewModel4 = iMMarkDownMsgTextView.d;
                            if (selectableTextViewModel4 != null) {
                                selectableTextViewModel4.hideSelection();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.OnSelectListener
                        public final void onTextSelected(TextSelectHelper.SelectedTextInfo selectedTextInfo, int i, int i2) {
                            TextSelectHelper.SelectionInfo selectionInfo;
                            TextSelectHelper.SelectionInfo selectionInfo2;
                            Intrinsics.checkNotNullParameter(selectedTextInfo, "selectedTextInfo");
                            String str = null;
                            if (selectedTextInfo.LIZ) {
                                InterfaceC2297201Ep9 interfaceC2297201Ep9 = r4;
                                CharSequence subSequence = selectedTextInfo.subSequence;
                                Intrinsics.checkNotNullExpressionValue(subSequence, "subSequence");
                                interfaceC2297201Ep9.LIZJ(subSequence);
                                IMMarkDownMsgTextView iMMarkDownMsgTextView2 = iMMarkDownMsgTextView;
                                boolean z2 = zIsSelf;
                                TextSelectHelper textSelectHelper = iMMarkDownMsgTextView2.f;
                                if (textSelectHelper != null && (selectionInfo2 = textSelectHelper.getSelectionInfo()) != null) {
                                    str = selectionInfo2.LIZ;
                                }
                                iMMarkDownMsgTextView2.LIZ(i, i2, str, z2);
                                return;
                            }
                            if (z) {
                                InterfaceC2297201Ep9 interfaceC2297201Ep92 = r4;
                                CharSequence subSequence2 = selectedTextInfo.subSequence;
                                Intrinsics.checkNotNullExpressionValue(subSequence2, "subSequence");
                                interfaceC2297201Ep92.LIZJ(subSequence2);
                                IMMarkDownMsgTextView iMMarkDownMsgTextView3 = iMMarkDownMsgTextView;
                                boolean z3 = zIsSelf;
                                TextSelectHelper textSelectHelper2 = iMMarkDownMsgTextView3.f;
                                if (textSelectHelper2 != null && (selectionInfo = textSelectHelper2.getSelectionInfo()) != null) {
                                    str = selectionInfo.LIZ;
                                }
                                iMMarkDownMsgTextView3.LIZ(i, i2, str, z3);
                                return;
                            }
                            InterfaceC2297201Ep9 interfaceC2297201Ep93 = r4;
                            CharSequence subSequence3 = selectedTextInfo.subSequence;
                            Intrinsics.checkNotNullExpressionValue(subSequence3, "subSequence");
                            interfaceC2297201Ep93.LIZ(subSequence3);
                        }
                    });
                }
                C1CRP c1crp = iMMarkDownMsgTextView.c;
                TextSelectHelper textSelectHelper = iMMarkDownMsgTextView.f;
                if (c1crp.d == null) {
                    c1crp.d = new C2234771CSa(c1crp, textSelectHelper);
                }
            }
            if (z) {
                CharSequence text = iMMarkDownMsgTextView.c.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                r4.LIZJ(text);
                CharSequence text2 = iMMarkDownMsgTextView.c.getText();
                if (text2 != null) {
                    string = text2.toString();
                } else {
                    string = null;
                }
                iMMarkDownMsgTextView.LIZ(0, 0, string, zIsSelf);
            } else {
                CharSequence text3 = iMMarkDownMsgTextView.c.getText();
                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                r4.LIZ(text3);
            }
            TextSelectHelper textSelectHelper2 = iMMarkDownMsgTextView.f;
            if (textSelectHelper2 != null) {
                textSelectHelper2.show();
            }
        }
    }
}
