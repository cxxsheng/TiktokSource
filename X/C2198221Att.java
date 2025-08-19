package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricContributor;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackLyric;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricExtKt;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricsParseError;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Word;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.1Att, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198221Att {
    public final List<Sentence> LIZ;
    public final ArrayList<Sentence> LIZIZ;
    public final List<Sentence> LIZJ;

    public C2198221Att(NetLyricType lyricType, String content, NetLyricsLanguage netLyricsLanguage, TrackPlayable trackPlayable, Function1<? super LyricsParseError, Unit> function1) throws IOException {
        UserBrief user;
        UserBrief user2;
        long duration;
        long j;
        String nickname;
        List<Sentence> listListOf;
        NetLyricContributor lyricContributor;
        Intrinsics.checkNotNullParameter(lyricType, "lyricType");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(trackPlayable, "trackPlayable");
        ArrayList<Sentence> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        int i = C2198361Au7.LIZ[lyricType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                new AbstractC2200211Ax6() { // from class: X.1Ax4
                    public final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[(\\d+),(\\d+)\\]");
                    public final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\<(\\d+),(\\d+)(,\\d+)?\\>");

                    @Override // X.AbstractC2200211Ax6
                    public final void LIZIZ(ArrayList<Sentence> sentences, C2200221Ax7 lyricLine, Function1<? super LyricsParseError, Unit> function12) {
                        int i2;
                        boolean z;
                        Pair pair;
                        Intrinsics.checkNotNullParameter(sentences, "sentences");
                        Intrinsics.checkNotNullParameter(lyricLine, "lyricLine");
                        String str = lyricLine.LIZIZ;
                        Pattern mLineTimePattern = this.LIZ;
                        Intrinsics.checkNotNullExpressionValue(mLineTimePattern, "mLineTimePattern");
                        Matcher matcherLIZJ = C0IIE.LIZJ(mLineTimePattern, str);
                        ArrayList arrayList2 = new ArrayList();
                        while (true) {
                            i2 = 0;
                            if (matcherLIZJ != null && matcherLIZJ.find()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                break;
                            }
                            String strGroup = matcherLIZJ.group();
                            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                            String string = StringsKt__StringsKt.trim((CharSequence) strGroup).toString();
                            String strSubstring = string.substring(1, string.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                            if (listSplit$default.size() == 2) {
                                try {
                                    long j2 = Integer.parseInt((String) listSplit$default.get(0));
                                    pair = TuplesKt.to(Long.valueOf(j2), Long.valueOf(Integer.parseInt((String) listSplit$default.get(1)) + j2));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.krc.krc1", "palin1tipat1strttim1ms", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                if (pair != null) {
                                    arrayList2.add(new C2200231Ax8(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue(), matcherLIZJ.start(), matcherLIZJ.end()));
                                }
                            }
                            function12.invoke(AbstractC2200211Ax6.LIZJ(lyricLine, 2101103));
                        }
                        if (arrayList2.isEmpty()) {
                            function12.invoke(AbstractC2200211Ax6.LIZJ(lyricLine, 2101101));
                            return;
                        }
                        if (arrayList2.size() > 1) {
                            function12.invoke(AbstractC2200211Ax6.LIZJ(lyricLine, 2101102));
                        }
                        int size = arrayList2.size();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C2200231Ax8 c2200231Ax8 = (C2200231Ax8) next;
                            if (i2 == size - 1) {
                                String strSubstring2 = str.substring(c2200231Ax8.LIZLLL, str.length());
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                LIZLLL(lyricLine, c2200231Ax8.LIZ, c2200231Ax8.LIZIZ, strSubstring2, sentences, function12);
                            } else {
                                C2200231Ax8 c2200231Ax82 = (C2200231Ax8) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i3);
                                if (c2200231Ax82 != null) {
                                    String strSubstring3 = str.substring(c2200231Ax8.LIZLLL, c2200231Ax82.LIZJ);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                    LIZLLL(lyricLine, c2200231Ax8.LIZ, c2200231Ax8.LIZIZ, strSubstring3, sentences, function12);
                                }
                            }
                            i2 = i3;
                        }
                    }

                    public static void LJ(String str, long j2, long j3, ArrayList arrayList2) {
                        long j4;
                        long j5;
                        long j6 = j2;
                        int i2 = 0;
                        if (str.length() == 0) {
                            return;
                        }
                        if (str.length() <= 1) {
                            arrayList2.add(new Word(str, j6, j3));
                            return;
                        }
                        String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
                        int length = string.length();
                        long jAbs = Math.abs(j3 - j6);
                        if (length != 0) {
                            jAbs /= string.length();
                        }
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null);
                        for (Object obj : StringsKt___StringsKt.toList(str)) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            char cCharValue = ((Character) obj).charValue();
                            if (i2 < iIndexOf$default) {
                                arrayList2.add(new Word(String.valueOf(cCharValue), j6, j6));
                            } else {
                                if (i2 >= string.length() + iIndexOf$default) {
                                    j4 = j3;
                                } else {
                                    j4 = j6;
                                }
                                if (i2 >= (string.length() + iIndexOf$default) - 1) {
                                    j5 = j3;
                                } else {
                                    j5 = j6 + jAbs;
                                }
                                arrayList2.add(new Word(String.valueOf(cCharValue), j4, j5));
                                j6 += jAbs;
                            }
                            i2 = i3;
                        }
                    }

                    @Override // X.AbstractC2200211Ax6
                    public final void LIZ(NetLyricType lyricType2, ArrayList<Sentence> sentences, String content2, NetLyricsLanguage netLyricsLanguage2, int i2, Function1<? super LyricsParseError, Unit> function12) throws IOException {
                        long jLongValue;
                        Word word;
                        Long lValueOf;
                        Intrinsics.checkNotNullParameter(lyricType2, "lyricType");
                        Intrinsics.checkNotNullParameter(sentences, "sentences");
                        Intrinsics.checkNotNullParameter(content2, "content");
                        super.LIZ(lyricType2, sentences, content2, netLyricsLanguage2, i2, function12);
                        if (sentences.size() > 0) {
                            Sentence sentence = sentences.get(sentences.size() - 1);
                            Intrinsics.checkNotNullExpressionValue(sentence, "get(...)");
                            Sentence sentence2 = sentence;
                            List<Word> list = sentence2.d;
                            if (list != null && (word = (Word) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null && (lValueOf = Long.valueOf(word.c)) != null && lValueOf.longValue() > 0) {
                                jLongValue = lValueOf.longValue();
                            } else if (i2 > 0) {
                                jLongValue = i2;
                            } else {
                                jLongValue = Long.MAX_VALUE;
                            }
                            sentence2.c = jLongValue;
                        }
                    }

                    public final void LIZLLL(C2200221Ax7 c2200221Ax7, long j2, long j3, String str, ArrayList<Sentence> arrayList2, Function1<? super LyricsParseError, Unit> function12) {
                        int i2;
                        boolean z;
                        Pair pair;
                        ArrayList arrayList3 = new ArrayList();
                        Pattern mWordTimePattern = this.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(mWordTimePattern, "mWordTimePattern");
                        Matcher matcherLIZJ = C0IIE.LIZJ(mWordTimePattern, str);
                        long jLongValue = j2;
                        while (true) {
                            i2 = 0;
                            if (matcherLIZJ != null && matcherLIZJ.find()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                break;
                            }
                            String strGroup = matcherLIZJ.group();
                            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                            String string = StringsKt__StringsKt.trim((CharSequence) strGroup).toString();
                            String strSubstring = string.substring(1, string.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).size() == 3) {
                                try {
                                    long j4 = j2 + Integer.parseInt((String) r3.get(0));
                                    pair = TuplesKt.to(Long.valueOf(j4), Long.valueOf(Integer.parseInt((String) r3.get(1)) + j4));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.krc.krc1", "pawotipat1strttim1ms", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                if (pair != null) {
                                    arrayList3.add(new C2200231Ax8(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue(), matcherLIZJ.start(), matcherLIZJ.end()));
                                    jLongValue = ((Number) pair.getSecond()).longValue();
                                }
                            }
                            function12.invoke(AbstractC2200211Ax6.LIZJ(c2200221Ax7, 2101103));
                            arrayList3.add(new C2200231Ax8(jLongValue, jLongValue, matcherLIZJ.start(), matcherLIZJ.end()));
                        }
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C2200231Ax8 c2200231Ax8 = (C2200231Ax8) next;
                            if (i2 == arrayList3.size() - 1) {
                                String strSubstring2 = str.substring(c2200231Ax8.LIZLLL, str.length());
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                LJ(strSubstring2, c2200231Ax8.LIZ, c2200231Ax8.LIZIZ, arrayList4);
                            } else {
                                C2200231Ax8 c2200231Ax82 = (C2200231Ax8) CollectionsKt___CollectionsKt.getOrNull(arrayList3, i3);
                                if (c2200231Ax82 != null) {
                                    String strSubstring3 = str.substring(c2200231Ax8.LIZLLL, c2200231Ax82.LIZJ);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                    LJ(strSubstring3, c2200231Ax8.LIZ, c2200231Ax8.LIZIZ, arrayList4);
                                }
                            }
                            i2 = i3;
                        }
                        if (arrayList4.isEmpty()) {
                            function12.invoke(AbstractC2200211Ax6.LIZJ(c2200221Ax7, 2101100));
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        Iterator it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            sb.append(((Word) it2.next()).a);
                        }
                        String string2 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        arrayList2.add(new Sentence(j2, arrayList4, j3, string2));
                    }
                }.LIZ(lyricType, arrayList, content, netLyricsLanguage, trackPlayable.getPlayDuration(), function1);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            new AbstractC2200211Ax6() { // from class: X.1Ax5
                public final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[(\\d+):(\\d+)([\\.:]\\d+)?\\]");

                /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
                
                    throw new java.lang.NumberFormatException();
                 */
                /* JADX WARN: Removed duplicated region for block: B:83:0x00f6 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:89:0x0121 A[SYNTHETIC] */
                @Override // X.AbstractC2200211Ax6
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(java.util.ArrayList<com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence> r27, X.C2200221Ax7 r28, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricsParseError, kotlin.Unit> r29) throws java.lang.NumberFormatException {
                    /*
                        Method dump skipped, instructions count: 447
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2200201Ax5.LIZIZ(java.util.ArrayList, X.1Ax7, kotlin.jvm.functions.Function1):void");
                }

                public final void LIZLLL(C2200221Ax7 c2200221Ax7, long j2, long j3, String str, ArrayList<Sentence> arrayList2, Function1<? super LyricsParseError, Unit> function12) {
                    if (StringsKt__StringsKt.trim((CharSequence) str).toString().length() == 0) {
                        function12.invoke(AbstractC2200211Ax6.LIZJ(c2200221Ax7, 2101100));
                    } else {
                        arrayList2.add(new Sentence(j2, null, j3, str));
                    }
                }

                @Override // X.AbstractC2200211Ax6
                public final void LIZ(NetLyricType lyricType2, ArrayList<Sentence> sentences, String content2, NetLyricsLanguage netLyricsLanguage2, int i2, Function1<? super LyricsParseError, Unit> function12) throws IOException {
                    long j2;
                    Sentence sentence;
                    Intrinsics.checkNotNullParameter(lyricType2, "lyricType");
                    Intrinsics.checkNotNullParameter(sentences, "sentences");
                    Intrinsics.checkNotNullParameter(content2, "content");
                    super.LIZ(lyricType2, sentences, content2, netLyricsLanguage2, i2, function12);
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(sentences, new Comparator() { // from class: X.1Av8
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return (int) (((Sentence) obj).b - ((Sentence) obj2).b);
                        }
                    });
                    Iterator<Sentence> it = sentences.iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        i3++;
                        Sentence next = it.next();
                        if (i3 < sentences.size() && (sentence = sentences.get(i3)) != null) {
                            next.c = sentence.b;
                        }
                    }
                    if (sentences.size() > 0) {
                        Sentence sentence2 = sentences.get(sentences.size() - 1);
                        Intrinsics.checkNotNullExpressionValue(sentence2, "get(...)");
                        Sentence sentence3 = sentence2;
                        if (i2 > 0) {
                            j2 = i2;
                        } else {
                            j2 = Long.MAX_VALUE;
                        }
                        sentence3.c = j2;
                    }
                }
            }.LIZ(lyricType, arrayList, content, netLyricsLanguage, trackPlayable.getPlayDuration(), function1);
        }
        List<Sentence> listLIZ = LyricExtKt.LIZ(trackPlayable, this);
        if (listLIZ != null) {
            this.LIZ = listLIZ;
        }
        Track track = trackPlayable.getTrack();
        Intrinsics.checkNotNullParameter(track, "<this>");
        TrackLyric trackLyric = track.getTrackLyric();
        if (trackLyric != null && CollectionsKt___CollectionsKt.firstOrNull((List) arrayList) != null) {
            NetLyricContributor lyricContributor2 = trackLyric.getLyricContributor();
            if (lyricContributor2 != null) {
                user = lyricContributor2.getUser();
            } else {
                user = null;
            }
            NetLyricsLanguage.Companion.getClass();
            NetLyricsLanguage translationLanguage = NetLyricsLanguage.TRANSLATION_DEFAULT_LANGUAGE;
            Intrinsics.checkNotNullParameter(translationLanguage, "translationLanguage");
            TrackLyric trackLyricLIZ = C2198061Atd.LIZ(track, translationLanguage);
            if (trackLyricLIZ != null && (lyricContributor = trackLyricLIZ.getLyricContributor()) != null) {
                user2 = lyricContributor.getUser();
            } else {
                user2 = null;
            }
            if (user == null && user2 == null) {
                return;
            }
            if (track.getDuration() > 0) {
                duration = track.getDuration();
            } else {
                duration = Long.MAX_VALUE;
            }
            Sentence sentence = (Sentence) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
            if (sentence != null) {
                j = sentence.c;
            } else {
                j = duration;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1900440zRf.LJFF(R.string.__res_0x7f11563f));
            if (user != null) {
                nickname = user.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1900440zRf.LJFF(R.string.__res_0x7f118d2c));
            sb2.append(user2 != null ? user2.getNickname() : null);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (user != null) {
                if (user2 != null) {
                    if (!Intrinsics.areEqual(user.getId(), user2.getId())) {
                        Sentence sentence2 = new Sentence(j, j + ((duration - j) / 2), strRelease);
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Sentence[]{sentence2, new Sentence(sentence2.c, duration, strRelease2)});
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(C1900440zRf.LJFF(R.string.__res_0x7f11059e));
                        sb3.append(user.getNickname());
                        strRelease2 = StringBuilderCache.release(sb3);
                        strRelease = strRelease2;
                        listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Sentence(j, duration, strRelease));
                    }
                } else {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Sentence(j, duration, strRelease));
                }
            } else {
                strRelease = strRelease2;
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Sentence(j, duration, strRelease));
            }
            if (listListOf == null) {
                return;
            }
            this.LIZJ = listListOf;
        }
    }
}
