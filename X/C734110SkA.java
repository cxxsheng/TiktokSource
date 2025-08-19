package X;

import com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734110SkA {
    public static final UtteranceWithWords LIZ(UtteranceWithWords subtitle, int i) {
        int endTime;
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.joinToString$default(subtitle.getWords(), "", null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(244), 30, null), subtitle.getText())) {
            StringBuilder sb = new StringBuilder();
            Iterator<Utterance> it = subtitle.getWords().iterator();
            while (true) {
                if (it.hasNext()) {
                    Utterance next = it.next();
                    sb.append(next.getText());
                    if (sb.length() == i) {
                        endTime = next.getEndTime();
                        break;
                    }
                } else {
                    endTime = 0;
                    break;
                }
            }
        } else {
            endTime = (((subtitle.getEndTime() - subtitle.getStartTime()) / subtitle.getText().length()) * i) + subtitle.getStartTime();
        }
        ArrayList<Utterance> subWords = subtitle.getSubWords(i, subtitle.getWords().size());
        ArrayList<Utterance> subWords2 = subtitle.getSubWords(0, i);
        String strSubstring = subtitle.getText().substring(i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int endTime2 = subtitle.getEndTime();
        ArrayList arrayList = new ArrayList();
        ArrayList<Highlight> highlight = subtitle.getHighlight();
        if (highlight != null) {
            Iterator<Highlight> it2 = highlight.iterator();
            while (it2.hasNext()) {
                Highlight next2 = it2.next();
                if (next2.getStartIndex() >= i) {
                    arrayList.add(new Highlight(next2.getText(), next2.getStartIndex() - i, next2.getLength()));
                } else if (next2.getStartIndex() < i && next2.getStartIndex() + next2.getLength() > i) {
                    String string = next2.getText().subSequence(i - next2.getStartIndex(), next2.getText().length()).toString();
                    arrayList.add(new Highlight(string, 0, string.length()));
                }
            }
        }
        UtteranceWithWords utteranceWithWords = new UtteranceWithWords(endTime, endTime2, strSubstring, subWords, 0, 0, arrayList, "", UUID.randomUUID().toString());
        String strSubstring2 = subtitle.getText().substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        subtitle.setText(strSubstring2);
        subtitle.setStartTime(subtitle.getStartTime());
        subtitle.setEndTime(endTime);
        subtitle.setWords(subWords2);
        ArrayList<Highlight> arrayList2 = new ArrayList<>();
        ArrayList<Highlight> highlight2 = subtitle.getHighlight();
        if (highlight2 != null) {
            Iterator<Highlight> it3 = highlight2.iterator();
            while (it3.hasNext()) {
                Highlight next3 = it3.next();
                if (next3.getStartIndex() + next3.getLength() <= i) {
                    arrayList2.add(next3);
                } else if (next3.getStartIndex() < i && next3.getStartIndex() + next3.getLength() > i) {
                    String string2 = next3.getText().subSequence(0, i - next3.getStartIndex()).toString();
                    arrayList2.add(new Highlight(string2, next3.getStartIndex(), string2.length()));
                }
            }
        }
        subtitle.setHighlight(arrayList2);
        return utteranceWithWords;
    }
}
