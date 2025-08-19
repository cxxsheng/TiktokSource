package X;

import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetColour;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackColors;
import com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ao0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194571Ao0 {
    public static final boolean LJII(Track track) {
        MediaResType mediaResType;
        Intrinsics.checkNotNullParameter(track, "<this>");
        PlayerInfo playerInfo = track.getPlayerInfo();
        if (playerInfo != null) {
            mediaResType = playerInfo.getMediaResType();
        } else {
            mediaResType = null;
        }
        if (mediaResType == MediaResType.PREVIEW) {
            return true;
        }
        return false;
    }

    public static final int LIZ(Track track) {
        NetTrackColors colors;
        NetColour normalLyricColor;
        String colorHexString;
        if (track != null && (colors = track.getColors()) != null && (normalLyricColor = colors.getNormalLyricColor()) != null && (colorHexString = normalLyricColor.getColorHexString()) != null) {
            return C1900440zRf.LIZIZ(colorHexString, C1900440zRf.LIZ(R.color.transparent, null));
        }
        return LongLyricsTheme.L;
    }

    public static final int LIZIZ(Track track) {
        NetTrackColors colors;
        NetColour playingLyricColor;
        String colorHexString;
        if (track != null && (colors = track.getColors()) != null && (playingLyricColor = colors.getPlayingLyricColor()) != null && (colorHexString = playingLyricColor.getColorHexString()) != null) {
            return C1900440zRf.LIZIZ(colorHexString, C1900440zRf.LIZ(R.color.transparent, null));
        }
        return LongLyricsTheme.K;
    }

    public static final int LIZJ(Track track) {
        NetTrackColors colors;
        NetColour normalLyricColor;
        String colorHexStringWithAlpha;
        if (track != null && (colors = track.getColors()) != null && (normalLyricColor = colors.getNormalLyricColor()) != null && (colorHexStringWithAlpha = normalLyricColor.getColorHexStringWithAlpha("26")) != null) {
            return C1900440zRf.LIZIZ(colorHexStringWithAlpha, C1900440zRf.LIZ(R.color.transparent, null));
        }
        return LongLyricsTheme.N;
    }

    public static final List<Integer> LIZLLL(Track track) {
        List<NetColour> coverGradientEffectColor;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(track, "<this>");
        NetTrackColors colors = track.getColors();
        if (colors == null || (coverGradientEffectColor = colors.getCoverGradientEffectColor()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = coverGradientEffectColor.iterator();
        while (it.hasNext()) {
            String colorHexString = ((NetColour) it.next()).getColorHexString();
            if (colorHexString != null && (numValueOf = Integer.valueOf(C1900440zRf.LIZIZ(colorHexString, C1900440zRf.LIZ(R.color.transparent, null)))) != null) {
                arrayList.add(numValueOf);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJ(com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo r3) {
        /*
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            int r2 = com.bytedance.common.utility.DeviceUtils.getScreenWidth(r0)
            r1 = 501(0x1f5, float:7.02E-43)
            if (r2 < 0) goto L3e
            if (r2 >= r1) goto L2e
            X.1Aq8 r2 = new X.AbstractC2195881Aq7() { // from class: X.1Aq8
                static {
                    /*
                        X.1Aq8 r0 = new X.1Aq8
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1Aq8) X.1Aq8.LIZJ X.1Aq8
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2195891Aq8.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 480(0x1e0, float:6.73E-43)
                        r1.<init>(r0, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2195891Aq8.<init>():void");
                }
            }
        L12:
            com.ss.android.ugc.aweme.miniluna.util.image.ImageTemplateType r1 = com.ss.android.ugc.aweme.miniluna.util.image.ImageTemplateType.RESIZE
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.1HjK r0 = new X.1HjK
            r0.<init>(r2, r1)
            if (r3 == 0) goto L2b
            java.lang.String r0 = r3.getFormatUri(r0)
            if (r0 != 0) goto L2d
        L2b:
            java.lang.String r0 = ""
        L2d:
            return r0
        L2e:
            r0 = 901(0x385, float:1.263E-42)
            if (r1 > r2) goto L3e
            if (r2 >= r0) goto L37
            X.1Aq9 r2 = new X.AbstractC2195881Aq7() { // from class: X.1Aq9
                static {
                    /*
                        X.1Aq9 r0 = new X.1Aq9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1Aq9) X.1Aq9.LIZJ X.1Aq9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2195901Aq9.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 540(0x21c, float:7.57E-43)
                        r1.<init>(r0, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2195901Aq9.<init>():void");
                }
            }
            goto L12
        L37:
            r0 = 1201(0x4b1, float:1.683E-42)
            if (r2 >= r0) goto L3e
            X.1AqA r2 = new X.AbstractC2195881Aq7() { // from class: X.1AqA
                static {
                    /*
                        X.1AqA r0 = new X.1AqA
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1AqA) X.1AqA.LIZJ X.1AqA
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2195911AqA.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 720(0x2d0, float:1.009E-42)
                        r1.<init>(r0, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2195911AqA.<init>():void");
                }
            }
            goto L12
        L3e:
            X.1Aq6 r2 = new X.AbstractC2195881Aq7() { // from class: X.1Aq6
                static {
                    /*
                        X.1Aq6 r0 = new X.1Aq6
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1Aq6) X.1Aq6.LIZJ X.1Aq6
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2195871Aq6.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1080(0x438, float:1.513E-42)
                        r1.<init>(r0, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2195871Aq6.<init>():void");
                }
            }
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194571Ao0.LJ(com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo):java.lang.String");
    }

    public static String LJFF(Track track) {
        Intrinsics.checkNotNullParameter(track, "<this>");
        String allArtistName = track.getAllArtistName("\u200b, ");
        String name = track.getAlbum().getName();
        if (allArtistName.length() > 0 && name.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(allArtistName);
            sb.append(" · ");
            sb.append(name);
            return StringBuilderCache.release(sb);
        }
        if (allArtistName.length() > 0) {
            return allArtistName;
        }
        if (name.length() > 0) {
            return name;
        }
        return "";
    }

    public static final CharSequence LJI(Track track) {
        Intrinsics.checkNotNullParameter(track, "<this>");
        String subName = track.getSubName();
        if (subName != null && subName.length() != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(track.getName());
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 65288);
            sb.append(track.getSubName());
            sb.append((char) 65289);
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(spannableStringBuilderAppend);
            return spannableStringBuilderAppend;
        }
        return track.getName();
    }
}
