package androidx.exifinterface.media;

import X.C21736619vN;
import X.C21736819vP;
import X.C21736919vQ;
import X.C21741619wB;
import X.C21741919wE;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes41.dex */
public class ExifInterface {
    public static final Charset ASCII;
    public static final C21741919wE[] EXIF_POINTER_TAGS;
    public static final C21741919wE[][] EXIF_TAGS;
    public static final byte[] IDENTIFIER_EXIF_APP1;
    public static final byte[] IDENTIFIER_XMP_APP1;
    public static final C21741919wE[] IFD_EXIF_TAGS;
    public static final C21741919wE[] IFD_GPS_TAGS;
    public static final C21741919wE[] IFD_INTEROPERABILITY_TAGS;
    public static final C21741919wE[] IFD_THUMBNAIL_TAGS;
    public static final C21741919wE[] IFD_TIFF_TAGS;
    public static final C21741919wE JPEG_INTERCHANGE_FORMAT_LENGTH_TAG;
    public static final C21741919wE JPEG_INTERCHANGE_FORMAT_TAG;
    public static final C21741919wE[] ORF_CAMERA_SETTINGS_TAGS;
    public static final C21741919wE[] ORF_IMAGE_PROCESSING_TAGS;
    public static final C21741919wE[] ORF_MAKER_NOTE_TAGS;
    public static final C21741919wE[] PEF_TAGS;
    public static final String TAG_CAMARA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_ISO_SPEED_RATINGS = "ISOSpeedRatings";
    public static final C21741919wE TAG_RAF_IMAGE_SIZE;
    public static final int WHITEBALANCE_AUTO = 0;
    public static final int WHITEBALANCE_MANUAL = 1;
    public static final HashMap<Integer, Integer> sExifPointerTagMap;
    public static final HashMap<Integer, C21741919wE>[] sExifTagMapsForReading;
    public static final HashMap<String, C21741919wE>[] sExifTagMapsForWriting;
    public static SimpleDateFormat sFormatter;
    public static final Pattern sGpsTimestampPattern;
    public static final Pattern sNonZeroTimePattern;
    public static final HashSet<String> sTagSetForCompatibility;
    public AssetManager.AssetInputStream mAssetInputStream;
    public final HashMap<String, C21736819vP>[] mAttributes;
    public Set<Integer> mAttributesOffsets;
    public ByteOrder mExifByteOrder;
    public int mExifOffset;
    public String mFilename;
    public boolean mHasThumbnail;
    public boolean mIsSupportedFile;
    public int mMimeType;
    public boolean mModified;
    public int mOrfMakerNoteOffset;
    public int mOrfThumbnailLength;
    public int mOrfThumbnailOffset;
    public int mRw2JpgFromRawOffset;
    public FileDescriptor mSeekableFileDescriptor;
    public byte[] mThumbnailBytes;
    public int mThumbnailCompression;
    public int mThumbnailLength;
    public int mThumbnailOffset;
    public static final boolean DEBUG = Log.isLoggable("ExifInterface", 3);
    public static final List<Integer> ROTATION_ORDER = Arrays.asList(1, 6, 3, 8);
    public static final List<Integer> FLIPPED_ROTATION_ORDER = Arrays.asList(2, 7, 4, 5);
    public static final int[] BITS_PER_SAMPLE_RGB = {8, 8, 8};
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_1 = {4};
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_2 = {8};
    public static final byte[] JPEG_SIGNATURE = {-1, -40, -1};
    public static final byte[] HEIF_TYPE_FTYP = {102, 116, 121, 112};
    public static final byte[] HEIF_BRAND_MIF1 = {109, 105, 102, 49};
    public static final byte[] HEIF_BRAND_HEIC = {104, 101, 105, 99};
    public static final byte[] ORF_MAKER_NOTE_HEADER_1 = {79, 76, 89, 77, 80, 0};
    public static final byte[] ORF_MAKER_NOTE_HEADER_2 = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final String[] IFD_FORMAT_NAMES = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] IFD_FORMAT_BYTES_PER_FORMAT = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] EXIF_ASCII_PREFIX = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: androidx_exifinterface_media_ExifInterface_-1364346407_androidx_exifinterface_media_ExifInterface_getExifAttribute_super, reason: not valid java name */
    public static C21736819vP m76xaabd4746(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100054, exifInterface)) {
            return exifInterface.getExifAttribute(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100054, exifInterface, objArr)) {
            return exifInterface.getExifAttribute(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroidx/exifinterface/media/ExifInterface$ExifAttribute;");
        extraInfo.setHashTokenValue(-1364346407);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100054, "androidx/exifinterface/media/ExifInterface", "getExifAttribute", exifInterface, objArr, "androidx.exifinterface.media.ExifInterface$ExifAttribute", extraInfo);
        return resultPreInvoke.isIntercept() ? (C21736819vP) resultPreInvoke.getReturnValue() : exifInterface.getExifAttribute(str);
    }

    /* renamed from: androidx_exifinterface_media_ExifInterface_-1727549326_androidx_exifinterface_media_ExifInterface_getExifAttribute_super, reason: not valid java name */
    public static C21736819vP m77x7fd53be8(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100054, exifInterface)) {
            return exifInterface.getExifAttribute(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100054, exifInterface, objArr)) {
            return exifInterface.getExifAttribute(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroidx/exifinterface/media/ExifInterface$ExifAttribute;");
        extraInfo.setHashTokenValue(-1727549326);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100054, "androidx/exifinterface/media/ExifInterface", "getExifAttribute", exifInterface, objArr, "androidx.exifinterface.media.ExifInterface$ExifAttribute", extraInfo);
        return resultPreInvoke.isIntercept() ? (C21736819vP) resultPreInvoke.getReturnValue() : exifInterface.getExifAttribute(str);
    }

    /* renamed from: androidx_exifinterface_media_ExifInterface_-308528849_androidx_exifinterface_media_ExifInterface_getExifAttribute_super, reason: not valid java name */
    public static C21736819vP m78xcb613abd(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100054, exifInterface)) {
            return exifInterface.getExifAttribute(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100054, exifInterface, objArr)) {
            return exifInterface.getExifAttribute(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroidx/exifinterface/media/ExifInterface$ExifAttribute;");
        extraInfo.setHashTokenValue(-308528849);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100054, "androidx/exifinterface/media/ExifInterface", "getExifAttribute", exifInterface, objArr, "androidx.exifinterface.media.ExifInterface$ExifAttribute", extraInfo);
        return resultPreInvoke.isIntercept() ? (C21736819vP) resultPreInvoke.getReturnValue() : exifInterface.getExifAttribute(str);
    }

    /* renamed from: androidx_exifinterface_media_ExifInterface_-322584491_androidx_exifinterface_media_ExifInterface_getExifAttribute_super, reason: not valid java name */
    public static C21736819vP m79x305445ce(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100054, exifInterface)) {
            return exifInterface.getExifAttribute(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100054, exifInterface, objArr)) {
            return exifInterface.getExifAttribute(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroidx/exifinterface/media/ExifInterface$ExifAttribute;");
        extraInfo.setHashTokenValue(-322584491);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100054, "androidx/exifinterface/media/ExifInterface", "getExifAttribute", exifInterface, objArr, "androidx.exifinterface.media.ExifInterface$ExifAttribute", extraInfo);
        return resultPreInvoke.isIntercept() ? (C21736819vP) resultPreInvoke.getReturnValue() : exifInterface.getExifAttribute(str);
    }

    public static double[] androidx_exifinterface_media_ExifInterface_40059899_androidx_exifinterface_media_ExifInterface_getLatLong(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100053, exifInterface)) {
            return exifInterface.getLatLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100053, exifInterface, objArr)) {
            return exifInterface.getLatLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[D");
        extraInfo.setHashTokenValue(40059899);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, "double[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (double[]) resultPreInvoke.getReturnValue();
        }
        double[] latLong = exifInterface.getLatLong();
        heliosApiHook.postInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, latLong, extraInfo, true);
        return latLong;
    }

    public static C21736819vP androidx_exifinterface_media_ExifInterface_43477718_androidx_exifinterface_media_ExifInterface_getExifAttribute_super(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100054, exifInterface)) {
            return exifInterface.getExifAttribute(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100054, exifInterface, objArr)) {
            return exifInterface.getExifAttribute(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroidx/exifinterface/media/ExifInterface$ExifAttribute;");
        extraInfo.setHashTokenValue(43477718);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100054, "androidx/exifinterface/media/ExifInterface", "getExifAttribute", exifInterface, objArr, "androidx.exifinterface.media.ExifInterface$ExifAttribute", extraInfo);
        return resultPreInvoke.isIntercept() ? (C21736819vP) resultPreInvoke.getReturnValue() : exifInterface.getExifAttribute(str);
    }

    public static C21736819vP androidx_exifinterface_media_ExifInterface_803746967_androidx_exifinterface_media_ExifInterface_getExifAttribute_super(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100054, exifInterface)) {
            return exifInterface.getExifAttribute(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100054, exifInterface, objArr)) {
            return exifInterface.getExifAttribute(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroidx/exifinterface/media/ExifInterface$ExifAttribute;");
        extraInfo.setHashTokenValue(803746967);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100054, "androidx/exifinterface/media/ExifInterface", "getExifAttribute", exifInterface, objArr, "androidx.exifinterface.media.ExifInterface$ExifAttribute", extraInfo);
        return resultPreInvoke.isIntercept() ? (C21736819vP) resultPreInvoke.getReturnValue() : exifInterface.getExifAttribute(str);
    }

    public boolean hasThumbnail() {
        return this.mHasThumbnail;
    }

    static {
        C21741919wE[] c21741919wEArr = {new C21741919wE("NewSubfileType", 254, 4), new C21741919wE("SubfileType", 255, 4), new C21741919wE("ImageWidth", 256), new C21741919wE("ImageLength", 257), new C21741919wE("BitsPerSample", 258, 3), new C21741919wE("Compression", 259, 3), new C21741919wE("PhotometricInterpretation", 262, 3), new C21741919wE("ImageDescription", 270, 2), new C21741919wE("Make", 271, 2), new C21741919wE("Model", 272, 2), new C21741919wE("StripOffsets", 273), new C21741919wE("Orientation", 274, 3), new C21741919wE("SamplesPerPixel", 277, 3), new C21741919wE("RowsPerStrip", 278), new C21741919wE("StripByteCounts", 279), new C21741919wE("XResolution", 282, 5), new C21741919wE("YResolution", 283, 5), new C21741919wE("PlanarConfiguration", 284, 3), new C21741919wE("ResolutionUnit", 296, 3), new C21741919wE("TransferFunction", 301, 3), new C21741919wE("Software", 305, 2), new C21741919wE("DateTime", 306, 2), new C21741919wE("Artist", 315, 2), new C21741919wE("WhitePoint", 318, 5), new C21741919wE("PrimaryChromaticities", 319, 5), new C21741919wE("SubIFDPointer", 330, 4), new C21741919wE("JPEGInterchangeFormat", MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID, 4), new C21741919wE("JPEGInterchangeFormatLength", MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 4), new C21741919wE("YCbCrCoefficients", 529, 5), new C21741919wE("YCbCrSubSampling", 530, 3), new C21741919wE("YCbCrPositioning", 531, 3), new C21741919wE("ReferenceBlackWhite", 532, 5), new C21741919wE("Copyright", 33432, 2), new C21741919wE("ExifIFDPointer", 34665, 4), new C21741919wE("GPSInfoIFDPointer", 34853, 4), new C21741919wE("SensorTopBorder", 4, 4), new C21741919wE("SensorLeftBorder", 5, 4), new C21741919wE("SensorBottomBorder", 6, 4), new C21741919wE("SensorRightBorder", 7, 4), new C21741919wE("ISO", 23, 3), new C21741919wE("JpgFromRaw", 46, 7), new C21741919wE("Xmp", 700, 1)};
        IFD_TIFF_TAGS = c21741919wEArr;
        C21741919wE[] c21741919wEArr2 = {new C21741919wE("ExposureTime", 33434, 5), new C21741919wE("FNumber", 33437, 5), new C21741919wE("ExposureProgram", 34850, 3), new C21741919wE("SpectralSensitivity", 34852, 2), new C21741919wE("PhotographicSensitivity", 34855, 3), new C21741919wE("OECF", 34856, 7), new C21741919wE("ExifVersion", 36864, 2), new C21741919wE("DateTimeOriginal", 36867, 2), new C21741919wE("DateTimeDigitized", 36868, 2), new C21741919wE("ComponentsConfiguration", 37121, 7), new C21741919wE("CompressedBitsPerPixel", 37122, 5), new C21741919wE("ShutterSpeedValue", 37377, 10), new C21741919wE("ApertureValue", 37378, 5), new C21741919wE("BrightnessValue", 37379, 10), new C21741919wE("ExposureBiasValue", 37380, 10), new C21741919wE("MaxApertureValue", 37381, 5), new C21741919wE("SubjectDistance", 37382, 5), new C21741919wE("MeteringMode", 37383, 3), new C21741919wE("LightSource", 37384, 3), new C21741919wE("Flash", 37385, 3), new C21741919wE("FocalLength", 37386, 5), new C21741919wE("SubjectArea", 37396, 3), new C21741919wE("MakerNote", 37500, 7), new C21741919wE("UserComment", 37510, 7), new C21741919wE("SubSecTime", 37520, 2), new C21741919wE("SubSecTimeOriginal", 37521, 2), new C21741919wE("SubSecTimeDigitized", 37522, 2), new C21741919wE("FlashpixVersion", 40960, 7), new C21741919wE("ColorSpace", 40961, 3), new C21741919wE("PixelXDimension", 40962), new C21741919wE("PixelYDimension", 40963), new C21741919wE("RelatedSoundFile", 40964, 2), new C21741919wE("InteroperabilityIFDPointer", 40965, 4), new C21741919wE("FlashEnergy", 41483, 5), new C21741919wE("SpatialFrequencyResponse", 41484, 7), new C21741919wE("FocalPlaneXResolution", 41486, 5), new C21741919wE("FocalPlaneYResolution", 41487, 5), new C21741919wE("FocalPlaneResolutionUnit", 41488, 3), new C21741919wE("SubjectLocation", 41492, 3), new C21741919wE("ExposureIndex", 41493, 5), new C21741919wE("SensingMethod", 41495, 3), new C21741919wE("FileSource", 41728, 7), new C21741919wE("SceneType", 41729, 7), new C21741919wE("CFAPattern", 41730, 7), new C21741919wE("CustomRendered", 41985, 3), new C21741919wE("ExposureMode", 41986, 3), new C21741919wE("WhiteBalance", 41987, 3), new C21741919wE("DigitalZoomRatio", 41988, 5), new C21741919wE("FocalLengthIn35mmFilm", 41989, 3), new C21741919wE("SceneCaptureType", 41990, 3), new C21741919wE("GainControl", 41991, 3), new C21741919wE("Contrast", 41992, 3), new C21741919wE("Saturation", 41993, 3), new C21741919wE("Sharpness", 41994, 3), new C21741919wE("DeviceSettingDescription", 41995, 7), new C21741919wE("SubjectDistanceRange", 41996, 3), new C21741919wE("ImageUniqueID", 42016, 2), new C21741919wE("DNGVersion", 50706, 1), new C21741919wE("DefaultCropSize", 50720)};
        IFD_EXIF_TAGS = c21741919wEArr2;
        C21741919wE[] c21741919wEArr3 = {new C21741919wE("GPSVersionID", 0, 1), new C21741919wE("GPSLatitudeRef", 1, 2), new C21741919wE("GPSLatitude", 2, 5), new C21741919wE("GPSLongitudeRef", 3, 2), new C21741919wE("GPSLongitude", 4, 5), new C21741919wE("GPSAltitudeRef", 5, 1), new C21741919wE("GPSAltitude", 6, 5), new C21741919wE("GPSTimeStamp", 7, 5), new C21741919wE("GPSSatellites", 8, 2), new C21741919wE("GPSStatus", 9, 2), new C21741919wE("GPSMeasureMode", 10, 2), new C21741919wE("GPSDOP", 11, 5), new C21741919wE("GPSSpeedRef", 12, 2), new C21741919wE("GPSSpeed", 13, 5), new C21741919wE("GPSTrackRef", 14, 2), new C21741919wE("GPSTrack", 15, 5), new C21741919wE("GPSImgDirectionRef", 16, 2), new C21741919wE("GPSImgDirection", 17, 5), new C21741919wE("GPSMapDatum", 18, 2), new C21741919wE("GPSDestLatitudeRef", 19, 2), new C21741919wE("GPSDestLatitude", 20, 5), new C21741919wE("GPSDestLongitudeRef", 21, 2), new C21741919wE("GPSDestLongitude", 22, 5), new C21741919wE("GPSDestBearingRef", 23, 2), new C21741919wE("GPSDestBearing", 24, 5), new C21741919wE("GPSDestDistanceRef", 25, 2), new C21741919wE("GPSDestDistance", 26, 5), new C21741919wE("GPSProcessingMethod", 27, 7), new C21741919wE("GPSAreaInformation", 28, 7), new C21741919wE("GPSDateStamp", 29, 2), new C21741919wE("GPSDifferential", 30, 3)};
        IFD_GPS_TAGS = c21741919wEArr3;
        C21741919wE[] c21741919wEArr4 = {new C21741919wE("InteroperabilityIndex", 1, 2)};
        IFD_INTEROPERABILITY_TAGS = c21741919wEArr4;
        C21741919wE[] c21741919wEArr5 = {new C21741919wE("NewSubfileType", 254, 4), new C21741919wE("SubfileType", 255, 4), new C21741919wE("ThumbnailImageWidth", 256), new C21741919wE("ThumbnailImageLength", 257), new C21741919wE("BitsPerSample", 258, 3), new C21741919wE("Compression", 259, 3), new C21741919wE("PhotometricInterpretation", 262, 3), new C21741919wE("ImageDescription", 270, 2), new C21741919wE("Make", 271, 2), new C21741919wE("Model", 272, 2), new C21741919wE("StripOffsets", 273), new C21741919wE("ThumbnailOrientation", 274, 3), new C21741919wE("SamplesPerPixel", 277, 3), new C21741919wE("RowsPerStrip", 278), new C21741919wE("StripByteCounts", 279), new C21741919wE("XResolution", 282, 5), new C21741919wE("YResolution", 283, 5), new C21741919wE("PlanarConfiguration", 284, 3), new C21741919wE("ResolutionUnit", 296, 3), new C21741919wE("TransferFunction", 301, 3), new C21741919wE("Software", 305, 2), new C21741919wE("DateTime", 306, 2), new C21741919wE("Artist", 315, 2), new C21741919wE("WhitePoint", 318, 5), new C21741919wE("PrimaryChromaticities", 319, 5), new C21741919wE("SubIFDPointer", 330, 4), new C21741919wE("JPEGInterchangeFormat", MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID, 4), new C21741919wE("JPEGInterchangeFormatLength", MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 4), new C21741919wE("YCbCrCoefficients", 529, 5), new C21741919wE("YCbCrSubSampling", 530, 3), new C21741919wE("YCbCrPositioning", 531, 3), new C21741919wE("ReferenceBlackWhite", 532, 5), new C21741919wE("Copyright", 33432, 2), new C21741919wE("ExifIFDPointer", 34665, 4), new C21741919wE("GPSInfoIFDPointer", 34853, 4), new C21741919wE("DNGVersion", 50706, 1), new C21741919wE("DefaultCropSize", 50720)};
        IFD_THUMBNAIL_TAGS = c21741919wEArr5;
        TAG_RAF_IMAGE_SIZE = new C21741919wE("StripOffsets", 273, 3);
        C21741919wE[] c21741919wEArr6 = {new C21741919wE("ThumbnailImage", 256, 7), new C21741919wE("CameraSettingsIFDPointer", 8224, 4), new C21741919wE("ImageProcessingIFDPointer", 8256, 4)};
        ORF_MAKER_NOTE_TAGS = c21741919wEArr6;
        C21741919wE[] c21741919wEArr7 = {new C21741919wE("PreviewImageStart", 257, 4), new C21741919wE("PreviewImageLength", 258, 4)};
        ORF_CAMERA_SETTINGS_TAGS = c21741919wEArr7;
        C21741919wE[] c21741919wEArr8 = {new C21741919wE("AspectFrame", 4371, 3)};
        ORF_IMAGE_PROCESSING_TAGS = c21741919wEArr8;
        C21741919wE[] c21741919wEArr9 = {new C21741919wE("ColorSpace", 55, 3)};
        PEF_TAGS = c21741919wEArr9;
        EXIF_TAGS = new C21741919wE[][]{c21741919wEArr, c21741919wEArr2, c21741919wEArr3, c21741919wEArr4, c21741919wEArr5, c21741919wEArr, c21741919wEArr6, c21741919wEArr7, c21741919wEArr8, c21741919wEArr9};
        EXIF_POINTER_TAGS = new C21741919wE[]{new C21741919wE("SubIFDPointer", 330, 4), new C21741919wE("ExifIFDPointer", 34665, 4), new C21741919wE("GPSInfoIFDPointer", 34853, 4), new C21741919wE("InteroperabilityIFDPointer", 40965, 4), new C21741919wE("CameraSettingsIFDPointer", 8224, 1), new C21741919wE("ImageProcessingIFDPointer", 8256, 1)};
        JPEG_INTERCHANGE_FORMAT_TAG = new C21741919wE("JPEGInterchangeFormat", MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID, 4);
        JPEG_INTERCHANGE_FORMAT_LENGTH_TAG = new C21741919wE("JPEGInterchangeFormatLength", MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 4);
        sExifTagMapsForReading = new HashMap[10];
        sExifTagMapsForWriting = new HashMap[10];
        sTagSetForCompatibility = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        sExifPointerTagMap = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        ASCII = charsetForName;
        IDENTIFIER_EXIF_APP1 = "Exif\u0000\u0000".getBytes(charsetForName);
        IDENTIFIER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        sFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C21741919wE[][] c21741919wEArr10 = EXIF_TAGS;
            if (i < c21741919wEArr10.length) {
                sExifTagMapsForReading[i] = new HashMap<>();
                sExifTagMapsForWriting[i] = new HashMap<>();
                for (C21741919wE c21741919wE : c21741919wEArr10[i]) {
                    sExifTagMapsForReading[i].put(Integer.valueOf(c21741919wE.LIZ), c21741919wE);
                    sExifTagMapsForWriting[i].put(c21741919wE.LIZIZ, c21741919wE);
                }
                i++;
            } else {
                HashMap<Integer, Integer> map = sExifPointerTagMap;
                C21741919wE[] c21741919wEArr11 = EXIF_POINTER_TAGS;
                map.put(Integer.valueOf(c21741919wEArr11[0].LIZ), 5);
                map.put(Integer.valueOf(c21741919wEArr11[1].LIZ), 1);
                map.put(Integer.valueOf(c21741919wEArr11[2].LIZ), 2);
                map.put(Integer.valueOf(c21741919wEArr11[3].LIZ), 3);
                map.put(Integer.valueOf(c21741919wEArr11[4].LIZ), 7);
                map.put(Integer.valueOf(c21741919wEArr11[5].LIZ), 8);
                sNonZeroTimePattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*[1-9].*");
                sGpsTimestampPattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
        }
    }

    public byte[] getThumbnail() {
        int i = this.mThumbnailCompression;
        if (i != 6 && i != 7) {
            return null;
        }
        return getThumbnailBytes();
    }

    public void resetOrientation() {
        setAttribute("Orientation", Integer.toString(1));
    }

    public long getDateTime() {
        return parseDateTime(getAttribute("DateTime"), getAttribute("SubSecTime"));
    }

    public long getDateTimeDigitized() {
        return parseDateTime(getAttribute("DateTimeDigitized"), getAttribute("SubSecTimeDigitized"));
    }

    public long getDateTimeOriginal() {
        return parseDateTime(getAttribute("DateTimeOriginal"), getAttribute("SubSecTimeOriginal"));
    }

    public boolean isFlipped() {
        int attributeInt = getAttributeInt("Orientation", 1);
        if (attributeInt == 2 || attributeInt == 7 || attributeInt == 4 || attributeInt == 5) {
            return true;
        }
        return false;
    }

    public boolean isThumbnailCompressed() {
        if (!this.mHasThumbnail) {
            return false;
        }
        int i = this.mThumbnailCompression;
        if (i != 6 && i != 7) {
            return false;
        }
        return true;
    }

    private void printAttributes() {
        int i = 0;
        while (true) {
            HashMap<String, C21736819vP>[] mapArr = this.mAttributes;
            if (i < mapArr.length) {
                Iterator<Map.Entry<String, C21736819vP>> it = mapArr[i].entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void flipHorizontally() {
        int i = 1;
        switch (getAttributeInt("Orientation", 1)) {
            case 1:
                i = 2;
                break;
            case 2:
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 3;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 5;
                break;
            case 7:
                i = 8;
                break;
            case 8:
                i = 7;
                break;
            default:
                i = 0;
                break;
        }
        setAttribute("Orientation", Integer.toString(i));
    }

    public void flipVertically() {
        int i = 1;
        switch (getAttributeInt("Orientation", 1)) {
            case 1:
                i = 4;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 2;
                break;
            case 4:
                break;
            case 5:
                i = 8;
                break;
            case 6:
                i = 7;
                break;
            case 7:
                i = 6;
                break;
            case 8:
                i = 5;
                break;
            default:
                i = 0;
                break;
        }
        setAttribute("Orientation", Integer.toString(i));
    }

    public double[] getLatLong() {
        String attribute = getAttribute("GPSLatitude");
        String attribute2 = getAttribute("GPSLatitudeRef");
        String attribute3 = getAttribute("GPSLongitude");
        String attribute4 = getAttribute("GPSLongitudeRef");
        if (attribute != null && attribute2 != null && attribute3 != null && attribute4 != null) {
            try {
                return new double[]{convertRationalLatLonToDouble(attribute, attribute2), convertRationalLatLonToDouble(attribute3, attribute4)};
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        return null;
    }

    public int getRotationDegrees() {
        switch (getAttributeInt("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public long[] getThumbnailRange() {
        if (!this.mModified) {
            if (this.mHasThumbnail) {
                return new long[]{this.mThumbnailOffset, this.mThumbnailLength};
            }
            return null;
        }
        throw new IllegalStateException("The underlying file has been modified since being parsed");
    }

    private void addDefaultValuesForCompatibility() {
        String attribute = getAttribute("DateTimeOriginal");
        if (attribute != null && getAttribute("DateTime") == null) {
            this.mAttributes[0].put("DateTime", C21736819vP.LIZ(attribute));
        }
        if (getAttribute("ImageWidth") == null) {
            this.mAttributes[0].put("ImageWidth", C21736819vP.LIZIZ(0L, this.mExifByteOrder));
        }
        if (getAttribute("ImageLength") == null) {
            this.mAttributes[0].put("ImageLength", C21736819vP.LIZIZ(0L, this.mExifByteOrder));
        }
        if (getAttribute("Orientation") == null) {
            this.mAttributes[0].put("Orientation", C21736819vP.LIZIZ(0L, this.mExifByteOrder));
        }
        if (getAttribute("LightSource") == null) {
            this.mAttributes[1].put("LightSource", C21736819vP.LIZIZ(0L, this.mExifByteOrder));
        }
    }

    public long getGpsDateTime() {
        String attribute = getAttribute("GPSDateStamp");
        String attribute2 = getAttribute("GPSTimeStamp");
        if (attribute != null && attribute2 != null) {
            Pattern pattern = sNonZeroTimePattern;
            if (pattern.matcher(attribute).matches() || pattern.matcher(attribute2).matches()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(attribute);
                sb.append(' ');
                sb.append(attribute2);
                try {
                    Date date = sFormatter.parse(StringBuilderCache.release(sb), new ParsePosition(0));
                    if (date == null) {
                        return -1L;
                    }
                    return date.getTime();
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return -1L;
    }

    public Bitmap getThumbnailBitmap() throws Throwable {
        if (!this.mHasThumbnail) {
            return null;
        }
        if (this.mThumbnailBytes == null) {
            this.mThumbnailBytes = getThumbnailBytes();
        }
        int i = this.mThumbnailCompression;
        if (i != 6 && i != 7) {
            if (i == 1) {
                int length = this.mThumbnailBytes.length / 3;
                int[] iArr = new int[length];
                for (int i2 = 0; i2 < length; i2++) {
                    byte[] bArr = this.mThumbnailBytes;
                    int i3 = i2 * 3;
                    iArr[i2] = (bArr[i3] << 16) + (bArr[i3 + 1] << 8) + bArr[i3 + 2];
                }
                C21736819vP c21736819vP = this.mAttributes[4].get("ImageLength");
                C21736819vP c21736819vP2 = this.mAttributes[4].get("ImageWidth");
                if (c21736819vP != null && c21736819vP2 != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, c21736819vP2.LJII(this.mExifByteOrder), c21736819vP.LJII(this.mExifByteOrder), Bitmap.Config.ARGB_8888);
                }
            }
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(this.mThumbnailBytes, 0, this.mThumbnailLength);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.FileInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] getThumbnailBytes() throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r9.mHasThumbnail
            r8 = 0
            if (r0 != 0) goto L6
            return r8
        L6:
            byte[] r0 = r9.mThumbnailBytes
            if (r0 == 0) goto Lb
            return r0
        Lb:
            android.content.res.AssetManager$AssetInputStream r5 = r9.mAssetInputStream     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L92
            if (r5 == 0) goto L23
            boolean r0 = r5.markSupported()     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L21
            if (r0 == 0) goto L19
            r5.reset()     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L21
            goto L2e
        L19:
            closeQuietly(r5)
            return r8
        L1d:
            r1 = move-exception
            r0 = r8
            r8 = r5
            goto L89
        L21:
            r0 = r8
            goto L96
        L23:
            java.lang.String r0 = r9.mFilename     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L92
            if (r0 == 0) goto L30
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L92
            java.lang.String r0 = r9.mFilename     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L92
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L92
        L2e:
            r0 = r8
            goto L47
        L30:
            java.io.FileDescriptor r0 = r9.mSeekableFileDescriptor     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L92
            if (r0 == 0) goto L45
            java.io.FileDescriptor r0 = android.system.Os.dup(r0)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L92
            int r3 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L95
            r1 = 0
            android.system.Os.lseek(r0, r1, r3)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L95
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L95
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L95
            goto L47
        L45:
            r5 = r8
            r0 = r8
        L47:
            if (r5 == 0) goto L7c
            int r1 = r9.mThumbnailOffset     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            long r1 = (long) r1     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            long r6 = r5.skip(r1)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            int r1 = r9.mThumbnailOffset     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            long r2 = (long) r1
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            java.lang.String r4 = "Corrupted image"
            if (r1 != 0) goto L76
            int r1 = r9.mThumbnailLength     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            byte[] r3 = new byte[r1]     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            int r2 = r5.read(r3)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            int r1 = r9.mThumbnailLength     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            if (r2 != r1) goto L70
            r9.mThumbnailBytes = r3     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            closeQuietly(r5)
            if (r0 == 0) goto L6f
            closeFileDescriptor(r0)
        L6f:
            return r3
        L70:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            throw r1     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
        L76:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            throw r1     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
        L7c:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            r1.<init>()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
            throw r1     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L96
        L82:
            r1 = move-exception
            r8 = r5
            goto L89
        L85:
            r1 = move-exception
            r0 = r8
            goto L89
        L88:
            r1 = move-exception
        L89:
            closeQuietly(r8)
            if (r0 == 0) goto L91
            closeFileDescriptor(r0)
        L91:
            throw r1
        L92:
            r5 = r8
            r0 = r8
            goto L96
        L95:
            r5 = r8
        L96:
            closeQuietly(r5)
            if (r0 == 0) goto L9e
            closeFileDescriptor(r0)
        L9e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getThumbnailBytes():byte[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0 A[Catch: all -> 0x00ed, Exception -> 0x00f0, TryCatch #13 {Exception -> 0x00f0, all -> 0x00ed, blocks: (B:38:0x00a7, B:40:0x00b0, B:41:0x00b7, B:42:0x00bd, B:44:0x00c1), top: B:93:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bd A[Catch: all -> 0x00ed, Exception -> 0x00f0, TryCatch #13 {Exception -> 0x00f0, all -> 0x00ed, blocks: (B:38:0x00a7, B:40:0x00b0, B:41:0x00b7, B:42:0x00bd, B:44:0x00c1), top: B:93:0x00a7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void saveAttributes() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.saveAttributes():void");
    }

    public static void closeFileDescriptor(FileDescriptor fileDescriptor) throws ErrnoException {
        try {
            Os.close(fileDescriptor);
        } catch (Exception unused) {
        }
    }

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean isSeekableFD(FileDescriptor fileDescriptor) throws ErrnoException {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean hasAttribute(String str) {
        if (androidx_exifinterface_media_ExifInterface_803746967_androidx_exifinterface_media_ExifInterface_getExifAttribute_super(this, str) != null) {
            return true;
        }
        return false;
    }

    public static long[] convertToLongArray(Object obj) {
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            long[] jArr = new long[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                jArr[i] = iArr[i];
            }
            return jArr;
        }
        if (obj instanceof long[]) {
            return (long[]) obj;
        }
        return null;
    }

    public static boolean isJpegFormat(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = JPEG_SIGNATURE;
            if (i < bArr2.length) {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    private boolean isOrfFormat(byte[] bArr) throws IOException {
        C21736619vN c21736619vN = new C21736619vN(bArr);
        ByteOrder byteOrder = readByteOrder(c21736619vN);
        this.mExifByteOrder = byteOrder;
        c21736619vN.b = byteOrder;
        short s = c21736619vN.readShort();
        c21736619vN.close();
        if (s != 20306 && s != 21330) {
            return false;
        }
        return true;
    }

    private boolean isRafFormat(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    private boolean isRw2Format(byte[] bArr) throws IOException {
        C21736619vN c21736619vN = new C21736619vN(bArr);
        ByteOrder byteOrder = readByteOrder(c21736619vN);
        this.mExifByteOrder = byteOrder;
        c21736619vN.b = byteOrder;
        short s = c21736619vN.readShort();
        c21736619vN.close();
        if (s == 85) {
            return true;
        }
        return false;
    }

    private void removeAttribute(String str) {
        for (int i = 0; i < EXIF_TAGS.length; i++) {
            this.mAttributes[i].remove(str);
        }
    }

    public double getAltitude(double d) {
        double attributeDouble = getAttributeDouble("GPSAltitude", -1.0d);
        int i = -1;
        int attributeInt = getAttributeInt("GPSAltitudeRef", -1);
        if (attributeDouble >= 0.0d && attributeInt >= 0) {
            if (attributeInt != 1) {
                i = 1;
            }
            return attributeDouble * i;
        }
        return d;
    }

    public byte[] getAttributeBytes(String str) {
        if (str != null) {
            C21736819vP c21736819vPM79x305445ce = m79x305445ce(this, str);
            if (c21736819vPM79x305445ce != null) {
                return c21736819vPM79x305445ce.LIZLLL;
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public boolean getLatLong(float[] fArr) {
        double[] dArrAndroidx_exifinterface_media_ExifInterface_40059899_androidx_exifinterface_media_ExifInterface_getLatLong = androidx_exifinterface_media_ExifInterface_40059899_androidx_exifinterface_media_ExifInterface_getLatLong(this);
        if (dArrAndroidx_exifinterface_media_ExifInterface_40059899_androidx_exifinterface_media_ExifInterface_getLatLong == null) {
            return false;
        }
        fArr[0] = (float) dArrAndroidx_exifinterface_media_ExifInterface_40059899_androidx_exifinterface_media_ExifInterface_getLatLong[0];
        fArr[1] = (float) dArrAndroidx_exifinterface_media_ExifInterface_40059899_androidx_exifinterface_media_ExifInterface_getLatLong[1];
        return true;
    }

    public void setDateTime(long j) {
        setAttribute("DateTime", sFormatter.format(new Date(j)));
        setAttribute("SubSecTime", Long.toString(j % 1000));
    }

    public ExifInterface(String str) throws Throwable {
        C21741919wE[][] c21741919wEArr = EXIF_TAGS;
        this.mAttributes = new HashMap[c21741919wEArr.length];
        this.mAttributesOffsets = new HashSet(c21741919wEArr.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            initForFilename(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    private String convertDecimalDegree(double d) {
        long j = (long) d;
        double d2 = d - j;
        long j2 = (long) (d2 * 60.0d);
        long jRound = Math.round((d2 - (j2 / 60.0d)) * 3600.0d * 1.0E7d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("/1,");
        sb.append(j2);
        sb.append("/1,");
        sb.append(jRound);
        sb.append("/10000000");
        return StringBuilderCache.release(sb);
    }

    private C21736819vP getExifAttribute(String str) {
        if (str != null) {
            if (TAG_ISO_SPEED_RATINGS.equals(str)) {
                str = "PhotographicSensitivity";
            }
            for (int i = 0; i < EXIF_TAGS.length; i++) {
                C21736819vP c21736819vP = this.mAttributes[i].get(str);
                if (c21736819vP != null) {
                    return c21736819vP;
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    private int getMimeType(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (isJpegFormat(bArr)) {
            return 4;
        }
        if (isRafFormat(bArr)) {
            return 9;
        }
        if (isHeifFormat(bArr)) {
            return 12;
        }
        if (isOrfFormat(bArr)) {
            return 7;
        }
        if (isRw2Format(bArr)) {
            return 10;
        }
        return 0;
    }

    private void getRw2Attributes(C21736619vN c21736619vN) throws Throwable {
        getRawAttributes(c21736619vN);
        if (this.mAttributes[0].get("JpgFromRaw") != null) {
            getJpegAttributes(c21736619vN, this.mRw2JpgFromRawOffset, 5);
        }
        C21736819vP c21736819vP = this.mAttributes[0].get("ISO");
        C21736819vP c21736819vP2 = this.mAttributes[1].get("PhotographicSensitivity");
        if (c21736819vP != null && c21736819vP2 == null) {
            this.mAttributes[1].put("PhotographicSensitivity", c21736819vP);
        }
    }

    private void initForFilename(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (str != null) {
            FileInputStream fileInputStream2 = null;
            this.mAssetInputStream = null;
            this.mFilename = str;
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (isSeekableFD(fileInputStream.getFD())) {
                    this.mSeekableFileDescriptor = fileInputStream.getFD();
                } else {
                    this.mSeekableFileDescriptor = null;
                }
                loadAttributes(fileInputStream);
                closeQuietly(fileInputStream);
                return;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                closeQuietly(fileInputStream2);
                throw th;
            }
        }
        throw new NullPointerException("filename cannot be null");
    }

    private boolean isThumbnail(HashMap map) throws Throwable {
        C21736819vP c21736819vP = (C21736819vP) map.get("ImageLength");
        C21736819vP c21736819vP2 = (C21736819vP) map.get("ImageWidth");
        if (c21736819vP != null && c21736819vP2 != null) {
            int iLJII = c21736819vP.LJII(this.mExifByteOrder);
            int iLJII2 = c21736819vP2.LJII(this.mExifByteOrder);
            if (iLJII <= 512 && iLJII2 <= 512) {
                return true;
            }
            return false;
        }
        return false;
    }

    private ByteOrder readByteOrder(C21736619vN c21736619vN) throws IOException {
        short s = c21736619vN.readShort();
        if (s != 18761) {
            if (s == 19789) {
                return ByteOrder.BIG_ENDIAN;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid byte order: ");
            sb.append(Integer.toHexString(s));
            throw new IOException(StringBuilderCache.release(sb));
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    private void setThumbnailData(C21736619vN c21736619vN) throws Throwable {
        HashMap<String, C21736819vP> map = this.mAttributes[4];
        C21736819vP c21736819vP = map.get("Compression");
        if (c21736819vP != null) {
            int iLJII = c21736819vP.LJII(this.mExifByteOrder);
            this.mThumbnailCompression = iLJII;
            if (iLJII != 1) {
                if (iLJII != 6) {
                    if (iLJII != 7) {
                        return;
                    }
                } else {
                    handleThumbnailFromJfif(c21736619vN, map);
                    return;
                }
            }
            if (!isSupportedDataType(map)) {
                return;
            }
            handleThumbnailFromStrips(c21736619vN, map);
            return;
        }
        this.mThumbnailCompression = 6;
        handleThumbnailFromJfif(c21736619vN, map);
    }

    public long[] getAttributeRange(String str) {
        if (str != null) {
            if (!this.mModified) {
                C21736819vP c21736819vPM78xcb613abd = m78xcb613abd(this, str);
                if (c21736819vPM78xcb613abd != null) {
                    return new long[]{c21736819vPM78xcb613abd.LIZJ, c21736819vPM78xcb613abd.LIZLLL.length};
                }
                return null;
            }
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public void setAltitude(double d) {
        String str;
        if (d >= 0.0d) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        setAttribute("GPSAltitude", new C21736919vQ(Math.abs(d)).toString());
        setAttribute("GPSAltitudeRef", str);
    }

    public ExifInterface(File file) throws Throwable {
        C21741919wE[][] c21741919wEArr = EXIF_TAGS;
        this.mAttributes = new HashMap[c21741919wEArr.length];
        this.mAttributesOffsets = new HashSet(c21741919wEArr.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (file != null) {
            initForFilename(file.getAbsolutePath());
            return;
        }
        throw new NullPointerException("file cannot be null");
    }

    private void getRafAttributes(C21736619vN c21736619vN) throws IOException {
        c21736619vN.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        c21736619vN.read(bArr);
        c21736619vN.skipBytes(4);
        c21736619vN.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        getJpegAttributes(c21736619vN, i, 5);
        c21736619vN.LIZ(i2);
        c21736619vN.b = ByteOrder.BIG_ENDIAN;
        int i3 = c21736619vN.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            int unsignedShort = c21736619vN.readUnsignedShort();
            int unsignedShort2 = c21736619vN.readUnsignedShort();
            if (unsignedShort == TAG_RAF_IMAGE_SIZE.LIZ) {
                short s = c21736619vN.readShort();
                short s2 = c21736619vN.readShort();
                C21736819vP c21736819vPLJ = C21736819vP.LJ(s, this.mExifByteOrder);
                C21736819vP c21736819vPLJ2 = C21736819vP.LJ(s2, this.mExifByteOrder);
                this.mAttributes[0].put("ImageLength", c21736819vPLJ);
                this.mAttributes[0].put("ImageWidth", c21736819vPLJ2);
                return;
            }
            c21736619vN.skipBytes(unsignedShort2);
        }
    }

    private void getRawAttributes(C21736619vN c21736619vN) throws Throwable {
        C21736819vP c21736819vP;
        parseTiffHeaders(c21736619vN, c21736619vN.available());
        readImageFileDirectory(c21736619vN, 0);
        updateImageSizeValues(c21736619vN, 0);
        updateImageSizeValues(c21736619vN, 5);
        updateImageSizeValues(c21736619vN, 4);
        validateImages(c21736619vN);
        if (this.mMimeType == 8 && (c21736819vP = this.mAttributes[1].get("MakerNote")) != null) {
            C21736619vN c21736619vN2 = new C21736619vN(c21736819vP.LIZLLL);
            c21736619vN2.b = this.mExifByteOrder;
            c21736619vN2.LIZ(6L);
            readImageFileDirectory(c21736619vN2, 9);
            C21736819vP c21736819vP2 = this.mAttributes[9].get("ColorSpace");
            if (c21736819vP2 != null) {
                this.mAttributes[1].put("ColorSpace", c21736819vP2);
            }
        }
    }

    private boolean isSupportedDataType(HashMap map) throws Throwable {
        C21736819vP c21736819vP;
        C21736819vP c21736819vP2 = (C21736819vP) map.get("BitsPerSample");
        if (c21736819vP2 != null) {
            int[] iArr = (int[]) c21736819vP2.LJIIIZ(this.mExifByteOrder);
            int[] iArr2 = BITS_PER_SAMPLE_RGB;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.mMimeType == 3 && (c21736819vP = (C21736819vP) map.get("PhotometricInterpretation")) != null) {
                int iLJII = c21736819vP.LJII(this.mExifByteOrder);
                if (iLJII == 1) {
                    if (!Arrays.equals(iArr, BITS_PER_SAMPLE_GREYSCALE_2)) {
                        return false;
                    }
                } else if (iLJII != 6 || !Arrays.equals(iArr, iArr2)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    private void validateImages(InputStream inputStream) throws Throwable {
        swapBasedOnImageSize(0, 5);
        swapBasedOnImageSize(0, 4);
        swapBasedOnImageSize(5, 4);
        C21736819vP c21736819vP = this.mAttributes[1].get("PixelXDimension");
        C21736819vP c21736819vP2 = this.mAttributes[1].get("PixelYDimension");
        if (c21736819vP != null && c21736819vP2 != null) {
            this.mAttributes[0].put("ImageWidth", c21736819vP);
            this.mAttributes[0].put("ImageLength", c21736819vP2);
        }
        if (this.mAttributes[4].isEmpty() && isThumbnail(this.mAttributes[5])) {
            HashMap<String, C21736819vP>[] mapArr = this.mAttributes;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        isThumbnail(this.mAttributes[4]);
    }

    public void rotate(int i) {
        if (i % 90 == 0) {
            int attributeInt = getAttributeInt("Orientation", 1);
            List<Integer> list = ROTATION_ORDER;
            int iIntValue = 0;
            if (list.contains(Integer.valueOf(attributeInt))) {
                int iIndexOf = (list.indexOf(Integer.valueOf(attributeInt)) + (i / 90)) % 4;
                if (iIndexOf < 0) {
                    iIntValue = 4;
                }
                iIntValue = list.get(iIndexOf + iIntValue).intValue();
            } else {
                List<Integer> list2 = FLIPPED_ROTATION_ORDER;
                if (list2.contains(Integer.valueOf(attributeInt))) {
                    int iIndexOf2 = (list2.indexOf(Integer.valueOf(attributeInt)) + (i / 90)) % 4;
                    if (iIndexOf2 < 0) {
                        iIntValue = 4;
                    }
                    iIntValue = list2.get(iIndexOf2 + iIntValue).intValue();
                }
            }
            setAttribute("Orientation", Integer.toString(iIntValue));
            return;
        }
        throw new IllegalArgumentException("degree should be a multiple of 90");
    }

    public void setGpsInfo(Location location) {
        if (location == null) {
            return;
        }
        setAttribute("GPSProcessingMethod", location.getProvider());
        setLatLong(location.getLatitude(), location.getLongitude());
        setAltitude(location.getAltitude());
        setAttribute("GPSSpeedRef", "K");
        setAttribute("GPSSpeed", new C21736919vQ((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = sFormatter.format(new Date(location.getTime())).split("\\s+", -1);
        setAttribute("GPSDateStamp", strArrSplit[0]);
        setAttribute("GPSTimeStamp", strArrSplit[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExifInterface(java.io.InputStream r4) {
        /*
            r3 = this;
            r3.<init>()
            X.19wE[][] r2 = androidx.exifinterface.media.ExifInterface.EXIF_TAGS
            int r0 = r2.length
            java.util.HashMap[] r0 = new java.util.HashMap[r0]
            r3.mAttributes = r0
            java.util.HashSet r1 = new java.util.HashSet
            int r0 = r2.length
            r1.<init>(r0)
            r3.mAttributesOffsets = r1
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r3.mExifByteOrder = r0
            if (r4 == 0) goto L49
            r2 = 0
            r3.mFilename = r2
            boolean r0 = r4 instanceof android.content.res.AssetManager.AssetInputStream
            if (r0 == 0) goto L2a
            r0 = r4
            android.content.res.AssetManager$AssetInputStream r0 = (android.content.res.AssetManager.AssetInputStream) r0
            r3.mAssetInputStream = r0
            r3.mSeekableFileDescriptor = r2
        L26:
            r3.loadAttributes(r4)
            return
        L2a:
            boolean r0 = r4 instanceof java.io.FileInputStream
            if (r0 == 0) goto L44
            r1 = r4
            java.io.FileInputStream r1 = (java.io.FileInputStream) r1
            java.io.FileDescriptor r0 = r1.getFD()
            boolean r0 = isSeekableFD(r0)
            if (r0 == 0) goto L44
            r3.mAssetInputStream = r2
            java.io.FileDescriptor r0 = r1.getFD()
            r3.mSeekableFileDescriptor = r0
            goto L26
        L44:
            r3.mAssetInputStream = r2
            r3.mSeekableFileDescriptor = r2
            goto L26
        L49:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "inputStream cannot be null"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.<init>(java.io.InputStream):void");
    }

    private void getOrfAttributes(C21736619vN c21736619vN) throws Throwable {
        int[] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        getRawAttributes(c21736619vN);
        C21736819vP c21736819vP = this.mAttributes[1].get("MakerNote");
        if (c21736819vP != null) {
            C21736619vN c21736619vN2 = new C21736619vN(c21736819vP.LIZLLL);
            c21736619vN2.b = this.mExifByteOrder;
            byte[] bArr = ORF_MAKER_NOTE_HEADER_1;
            byte[] bArr2 = new byte[bArr.length];
            c21736619vN2.readFully(bArr2);
            c21736619vN2.LIZ(0L);
            byte[] bArr3 = ORF_MAKER_NOTE_HEADER_2;
            byte[] bArr4 = new byte[bArr3.length];
            c21736619vN2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c21736619vN2.LIZ(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c21736619vN2.LIZ(12L);
            }
            readImageFileDirectory(c21736619vN2, 6);
            C21736819vP c21736819vP2 = this.mAttributes[7].get("PreviewImageStart");
            C21736819vP c21736819vP3 = this.mAttributes[7].get("PreviewImageLength");
            if (c21736819vP2 != null && c21736819vP3 != null) {
                this.mAttributes[5].put("JPEGInterchangeFormat", c21736819vP2);
                this.mAttributes[5].put("JPEGInterchangeFormatLength", c21736819vP3);
            }
            C21736819vP c21736819vP4 = this.mAttributes[8].get("AspectFrame");
            if (c21736819vP4 != null && (iArr = (int[]) c21736819vP4.LJIIIZ(this.mExifByteOrder)) != null && iArr.length == 4 && (i = iArr[2]) > (i2 = iArr[0]) && (i3 = iArr[3]) > (i4 = iArr[1])) {
                int i5 = (i - i2) + 1;
                int i6 = (i3 - i4) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                C21736819vP c21736819vPLJ = C21736819vP.LJ(i5, this.mExifByteOrder);
                C21736819vP c21736819vPLJ2 = C21736819vP.LJ(i6, this.mExifByteOrder);
                this.mAttributes[0].put("ImageWidth", c21736819vPLJ);
                this.mAttributes[0].put("ImageLength", c21736819vPLJ2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0091, code lost:
    
        if (0 != 0) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean isHeifFormat(byte[] r17) throws java.io.IOException {
        /*
            r16 = this;
            r15 = 0
            r0 = 0
            X.19vN r8 = new X.19vN     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            r1 = r17
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            r8.b = r0     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            int r0 = r8.readInt()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            r7 = 4
            byte[] r4 = new byte[r7]     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            r8.read(r4)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            byte[] r0 = androidx.exifinterface.media.ExifInterface.HEIF_TYPE_FTYP     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            boolean r0 = java.util.Arrays.equals(r4, r0)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            if (r0 != 0) goto L24
            r8.close()
            return r15
        L24:
            r13 = 1
            int r0 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            r11 = 8
            if (r0 != 0) goto L3a
            long r2 = r8.readLong()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            r9 = 16
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 >= 0) goto L3c
            r8.close()
            return r15
        L3a:
            r9 = 8
        L3c:
            int r0 = r1.length     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            long r4 = (long) r0     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L44
            int r0 = r1.length     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
        L44:
            long r2 = r2 - r9
            int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r0 >= 0) goto L4d
            r8.close()
            return r15
        L4d:
            byte[] r6 = new byte[r7]     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            r11 = 0
            r10 = 0
            r9 = 0
        L53:
            r0 = 4
            long r4 = r2 / r0
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 >= 0) goto L97
            int r0 = r8.read(r6)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            if (r0 == r7) goto L62
            goto L84
        L62:
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 == 0) goto L82
            byte[] r0 = androidx.exifinterface.media.ExifInterface.HEIF_BRAND_MIF1     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            boolean r0 = java.util.Arrays.equals(r6, r0)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            r1 = 1
            if (r0 == 0) goto L71
            r10 = 1
            goto L7c
        L71:
            byte[] r0 = androidx.exifinterface.media.ExifInterface.HEIF_BRAND_HEIC     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            boolean r0 = java.util.Arrays.equals(r6, r0)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8d
            if (r0 == 0) goto L7a
            r9 = 1
        L7a:
            if (r10 == 0) goto L82
        L7c:
            if (r9 == 0) goto L82
            r8.close()
            return r1
        L82:
            long r11 = r11 + r13
            goto L53
        L84:
            r8.close()
            return r15
        L88:
            r0 = move-exception
            r8.close()
            throw r0
        L8d:
            r0 = r8
            goto L93
        L8f:
            r0 = move-exception
            throw r0
        L91:
            if (r0 == 0) goto L9a
        L93:
            r0.close()
            return r15
        L97:
            r8.close()
        L9a:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.isHeifFormat(byte[]):boolean");
    }

    private void loadAttributes(InputStream inputStream) {
        if (inputStream != null) {
            for (int i = 0; i < EXIF_TAGS.length; i++) {
                try {
                    try {
                        this.mAttributes[i] = new HashMap<>();
                    } catch (IOException unused) {
                        this.mIsSupportedFile = false;
                        addDefaultValuesForCompatibility();
                        if (!DEBUG) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    addDefaultValuesForCompatibility();
                    if (DEBUG) {
                        printAttributes();
                    }
                    throw th;
                }
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.mMimeType = getMimeType(bufferedInputStream);
            C21736619vN c21736619vN = new C21736619vN(bufferedInputStream);
            switch (this.mMimeType) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    getRawAttributes(c21736619vN);
                    break;
                case 4:
                    getJpegAttributes(c21736619vN, 0, 0);
                    break;
                case 7:
                    getOrfAttributes(c21736619vN);
                    break;
                case 9:
                    getRafAttributes(c21736619vN);
                    break;
                case 10:
                    getRw2Attributes(c21736619vN);
                    break;
                case 12:
                    getHeifAttributes(c21736619vN);
                    break;
            }
            setThumbnailData(c21736619vN);
            this.mIsSupportedFile = true;
            addDefaultValuesForCompatibility();
            if (!DEBUG) {
                return;
            }
            printAttributes();
            return;
        }
        throw new NullPointerException("inputstream shouldn't be null");
    }

    public String getAttribute(String str) {
        C21736919vQ[] c21736919vQArr;
        if (str != null) {
            C21736819vP c21736819vPM76xaabd4746 = m76xaabd4746(this, str);
            if (c21736819vPM76xaabd4746 != null) {
                if (!sTagSetForCompatibility.contains(str)) {
                    return c21736819vPM76xaabd4746.LJIIIIZZ(this.mExifByteOrder);
                }
                if (str.equals("GPSTimeStamp")) {
                    int i = c21736819vPM76xaabd4746.LIZ;
                    if ((i != 5 && i != 10) || (c21736919vQArr = (C21736919vQ[]) c21736819vPM76xaabd4746.LJIIIZ(this.mExifByteOrder)) == null || c21736919vQArr.length != 3) {
                        return null;
                    }
                    C21736919vQ c21736919vQ = c21736919vQArr[0];
                    C21736919vQ c21736919vQ2 = c21736919vQArr[1];
                    C21736919vQ c21736919vQ3 = c21736919vQArr[2];
                    return String.format("%02d:%02d:%02d", Integer.valueOf((int) (c21736919vQ.LIZ / c21736919vQ.LIZIZ)), Integer.valueOf((int) (c21736919vQ2.LIZ / c21736919vQ2.LIZIZ)), Integer.valueOf((int) (c21736919vQ3.LIZ / c21736919vQ3.LIZIZ)));
                }
                try {
                    return Double.toString(c21736819vPM76xaabd4746.LJI(this.mExifByteOrder));
                } catch (NumberFormatException unused) {
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public ExifInterface(FileDescriptor fileDescriptor) throws Throwable {
        boolean z;
        FileInputStream fileInputStream;
        C21741919wE[][] c21741919wEArr = EXIF_TAGS;
        this.mAttributes = new HashMap[c21741919wEArr.length];
        this.mAttributesOffsets = new HashSet(c21741919wEArr.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            this.mAssetInputStream = null;
            this.mFilename = null;
            if (isSeekableFD(fileDescriptor)) {
                this.mSeekableFileDescriptor = fileDescriptor;
                try {
                    fileDescriptor = Os.dup(fileDescriptor);
                    z = true;
                } catch (Exception e) {
                    throw new IOException("Failed to duplicate file descriptor", e);
                }
            } else {
                this.mSeekableFileDescriptor = null;
                z = false;
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
            } catch (Throwable th) {
                th = th;
                fileInputStream = null;
            }
            try {
                loadAttributes(fileInputStream);
                closeQuietly(fileInputStream);
                if (z) {
                    closeFileDescriptor(fileDescriptor);
                    return;
                }
                return;
            } catch (Throwable th2) {
                th = th2;
                closeQuietly(fileInputStream);
                if (z) {
                    closeFileDescriptor(fileDescriptor);
                }
                throw th;
            }
        }
        throw new NullPointerException("fileDescriptor cannot be null");
    }

    private void getHeifAttributes(final C21736619vN c21736619vN) throws IOException {
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(new MediaDataSource() { // from class: X.19vO
                public long a;

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }

                @Override // android.media.MediaDataSource
                public final long getSize() {
                    return -1L;
                }

                @Override // android.media.MediaDataSource
                public final int readAt(long j, byte[] bArr, int i2, int i3) {
                    if (i3 == 0) {
                        return 0;
                    }
                    if (j < 0) {
                        return -1;
                    }
                    try {
                        long j2 = this.a;
                        if (j2 != j) {
                            if (j2 >= 0 && j >= j2 + c21736619vN.available()) {
                                return -1;
                            }
                            c21736619vN.LIZ(j);
                            this.a = j;
                        }
                        if (i3 > c21736619vN.available()) {
                            i3 = c21736619vN.available();
                        }
                        int i4 = c21736619vN.read(bArr, i2, i3);
                        if (i4 >= 0) {
                            this.a += i4;
                            return i4;
                        }
                    } catch (IOException unused) {
                    }
                    this.a = -1L;
                    return -1;
                }
            });
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 33);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 34);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 26);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 17);
            if ("yes".equals(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6)) {
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 29);
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 30);
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 31);
            } else if ("yes".equals(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7)) {
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
            } else {
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = null;
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = null;
                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = null;
            }
            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                this.mAttributes[0].put("ImageWidth", C21736819vP.LJ(Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata), this.mExifByteOrder));
            }
            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
                this.mAttributes[0].put("ImageLength", C21736819vP.LJ(Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2), this.mExifByteOrder));
            }
            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 != null) {
                int i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
                if (i2 != 90) {
                    if (i2 != 180) {
                        if (i2 != 270) {
                            i = 1;
                        } else {
                            i = 8;
                        }
                    } else {
                        i = 3;
                    }
                } else {
                    i = 6;
                }
                this.mAttributes[0].put("Orientation", C21736819vP.LJ(i, this.mExifByteOrder));
            }
            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 != null && strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 != null) {
                int i3 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                int i4 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
                if (i4 > 6) {
                    c21736619vN.LIZ(i3);
                    byte[] bArr = new byte[6];
                    if (c21736619vN.read(bArr) == 6) {
                        int i5 = i4 - 6;
                        if (Arrays.equals(bArr, IDENTIFIER_EXIF_APP1)) {
                            byte[] bArr2 = new byte[i5];
                            if (c21736619vN.read(bArr2) == i5) {
                                readExifSegment(bArr2, 0);
                            } else {
                                throw new IOException("Can't read exif");
                            }
                        } else {
                            throw new IOException("Invalid identifier");
                        }
                    } else {
                        throw new IOException("Can't read identifier");
                    }
                } else {
                    throw new IOException("Invalid exif length");
                }
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    public static Pair<Integer, Integer> guessDataFormat(String str) throws NumberFormatException {
        int iIntValue;
        int iIntValue2;
        if (str.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
            Pair<Integer, Integer> pairGuessDataFormat = guessDataFormat(strArrSplit[0]);
            if (((Integer) pairGuessDataFormat.first).intValue() == 2) {
                return pairGuessDataFormat;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair<Integer, Integer> pairGuessDataFormat2 = guessDataFormat(strArrSplit[i]);
                if (!((Integer) pairGuessDataFormat2.first).equals(pairGuessDataFormat.first) && !((Integer) pairGuessDataFormat2.second).equals(pairGuessDataFormat.first)) {
                    iIntValue = -1;
                } else {
                    iIntValue = ((Integer) pairGuessDataFormat.first).intValue();
                }
                if (((Integer) pairGuessDataFormat.second).intValue() != -1 && (((Integer) pairGuessDataFormat2.first).equals(pairGuessDataFormat.second) || ((Integer) pairGuessDataFormat2.second).equals(pairGuessDataFormat.second))) {
                    iIntValue2 = ((Integer) pairGuessDataFormat.second).intValue();
                } else {
                    iIntValue2 = -1;
                }
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairGuessDataFormat = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairGuessDataFormat = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairGuessDataFormat;
        }
        if (str.contains("/")) {
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j = (long) Double.parseDouble(strArrSplit2[0]);
                    long j2 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j >= 0 && j2 >= 0) {
                        if (j <= 2147483647L && j2 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused) {
                }
            }
            return new Pair<>(2, -1);
        }
        try {
            try {
                Long lValueOf = Long.valueOf(Long.parseLong(str));
                if (lValueOf.longValue() >= 0 && lValueOf.longValue() <= EnvExperiment.INTERVAL_MASK) {
                    return new Pair<>(3, 4);
                }
                if (lValueOf.longValue() < 0) {
                    return new Pair<>(9, -1);
                }
                return new Pair<>(4, -1);
            } catch (NumberFormatException unused2) {
                return new Pair<>(2, -1);
            }
        } catch (NumberFormatException unused3) {
            Double.parseDouble(str);
            return new Pair<>(12, -1);
        }
    }

    private void readExifSegment(byte[] bArr, int i) throws IOException {
        C21736619vN c21736619vN = new C21736619vN(bArr);
        parseTiffHeaders(c21736619vN, bArr.length);
        readImageFileDirectory(c21736619vN, i);
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 != -1) {
                i += i2;
                outputStream.write(bArr, 0, i2);
            } else {
                return i;
            }
        }
    }

    public static boolean startsWith(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private boolean updateAttribute(String str, C21736819vP c21736819vP) {
        boolean z = false;
        for (int i = 0; i < EXIF_TAGS.length; i++) {
            if (this.mAttributes[i].containsKey(str)) {
                this.mAttributes[i].put(str, c21736819vP);
                z = true;
            }
        }
        return z;
    }

    public double getAttributeDouble(String str, double d) {
        if (str != null) {
            C21736819vP c21736819vPAndroidx_exifinterface_media_ExifInterface_43477718_androidx_exifinterface_media_ExifInterface_getExifAttribute_super = androidx_exifinterface_media_ExifInterface_43477718_androidx_exifinterface_media_ExifInterface_getExifAttribute_super(this, str);
            if (c21736819vPAndroidx_exifinterface_media_ExifInterface_43477718_androidx_exifinterface_media_ExifInterface_getExifAttribute_super == null) {
                return d;
            }
            try {
                return c21736819vPAndroidx_exifinterface_media_ExifInterface_43477718_androidx_exifinterface_media_ExifInterface_getExifAttribute_super.LJI(this.mExifByteOrder);
            } catch (NumberFormatException unused) {
                return d;
            }
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public int getAttributeInt(String str, int i) {
        if (str != null) {
            C21736819vP c21736819vPM77x7fd53be8 = m77x7fd53be8(this, str);
            if (c21736819vPM77x7fd53be8 == null) {
                return i;
            }
            try {
                return c21736819vPM77x7fd53be8.LJII(this.mExifByteOrder);
            } catch (NumberFormatException unused) {
                return i;
            }
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public static long parseDateTime(String str, String str2) throws NumberFormatException {
        if (str != null && sNonZeroTimePattern.matcher(str).matches()) {
            try {
                Date date = sFormatter.parse(str, new ParsePosition(0));
                if (date == null) {
                    return -1L;
                }
                long time = date.getTime();
                if (str2 != null) {
                    try {
                        long j = Long.parseLong(str2);
                        while (j > 1000) {
                            j /= 10;
                        }
                        return time + j;
                    } catch (NumberFormatException unused) {
                        return time;
                    }
                }
                return time;
            } catch (IllegalArgumentException unused2) {
            }
        }
        return -1L;
    }

    private void retrieveJpegImageSize(C21736619vN c21736619vN, int i) throws IOException {
        C21736819vP c21736819vP;
        C21736819vP c21736819vP2 = this.mAttributes[i].get("ImageLength");
        C21736819vP c21736819vP3 = this.mAttributes[i].get("ImageWidth");
        if ((c21736819vP2 == null || c21736819vP3 == null) && (c21736819vP = this.mAttributes[i].get("JPEGInterchangeFormat")) != null) {
            getJpegAttributes(c21736619vN, c21736819vP.LJII(this.mExifByteOrder), i);
        }
    }

    private void handleThumbnailFromJfif(C21736619vN c21736619vN, HashMap map) throws Throwable {
        int i;
        C21736819vP c21736819vP = (C21736819vP) map.get("JPEGInterchangeFormat");
        C21736819vP c21736819vP2 = (C21736819vP) map.get("JPEGInterchangeFormatLength");
        if (c21736819vP != null && c21736819vP2 != null) {
            int iLJII = c21736819vP.LJII(this.mExifByteOrder);
            int iMin = Math.min(c21736819vP2.LJII(this.mExifByteOrder), c21736619vN.c - iLJII);
            int i2 = this.mMimeType;
            if (i2 != 4 && i2 != 9 && i2 != 10) {
                if (i2 == 7) {
                    i = this.mOrfMakerNoteOffset;
                }
                if (iLJII <= 0 && iMin > 0) {
                    this.mHasThumbnail = true;
                    this.mThumbnailOffset = iLJII;
                    this.mThumbnailLength = iMin;
                    if (this.mFilename == null && this.mAssetInputStream == null && this.mSeekableFileDescriptor == null) {
                        byte[] bArr = new byte[iMin];
                        c21736619vN.LIZ(iLJII);
                        c21736619vN.readFully(bArr);
                        this.mThumbnailBytes = bArr;
                        return;
                    }
                    return;
                }
            }
            i = this.mExifOffset;
            iLJII += i;
            if (iLJII <= 0) {
            }
        }
    }

    private void handleThumbnailFromStrips(C21736619vN c21736619vN, HashMap map) throws IOException {
        C21736819vP c21736819vP = (C21736819vP) map.get("StripOffsets");
        C21736819vP c21736819vP2 = (C21736819vP) map.get("StripByteCounts");
        if (c21736819vP != null && c21736819vP2 != null) {
            long[] jArrConvertToLongArray = convertToLongArray(c21736819vP.LJIIIZ(this.mExifByteOrder));
            long[] jArrConvertToLongArray2 = convertToLongArray(c21736819vP2.LJIIIZ(this.mExifByteOrder));
            if (jArrConvertToLongArray == null || jArrConvertToLongArray2 == null) {
                return;
            }
            long j = 0;
            for (long j2 : jArrConvertToLongArray2) {
                j += j2;
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < jArrConvertToLongArray.length; i4++) {
                int i5 = (int) jArrConvertToLongArray[i4];
                int i6 = (int) jArrConvertToLongArray2[i4];
                int i7 = i5 - i2;
                c21736619vN.LIZ(i7);
                byte[] bArr2 = new byte[i6];
                c21736619vN.read(bArr2);
                i2 = i2 + i7 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            }
            this.mHasThumbnail = true;
            this.mThumbnailBytes = bArr;
            this.mThumbnailLength = i;
        }
    }

    private void parseTiffHeaders(C21736619vN c21736619vN, int i) throws IOException {
        ByteOrder byteOrder = readByteOrder(c21736619vN);
        this.mExifByteOrder = byteOrder;
        c21736619vN.b = byteOrder;
        int unsignedShort = c21736619vN.readUnsignedShort();
        int i2 = this.mMimeType;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid start code: ");
            sb.append(Integer.toHexString(unsignedShort));
            throw new IOException(StringBuilderCache.release(sb));
        }
        int i3 = c21736619vN.readInt();
        if (i3 >= 8 && i3 < i) {
            int i4 = i3 - 8;
            if (i4 > 0 && c21736619vN.skipBytes(i4) != i4) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Couldn't jump to first Ifd: ");
                sb2.append(i4);
                throw new IOException(StringBuilderCache.release(sb2));
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Invalid first Ifd offset: ");
        sb3.append(i3);
        throw new IOException(StringBuilderCache.release(sb3));
    }

    private void swapBasedOnImageSize(int i, int i2) throws Throwable {
        if (!this.mAttributes[i].isEmpty() && !this.mAttributes[i2].isEmpty()) {
            C21736819vP c21736819vP = this.mAttributes[i].get("ImageLength");
            C21736819vP c21736819vP2 = this.mAttributes[i].get("ImageWidth");
            C21736819vP c21736819vP3 = this.mAttributes[i2].get("ImageLength");
            C21736819vP c21736819vP4 = this.mAttributes[i2].get("ImageWidth");
            if (c21736819vP != null && c21736819vP2 != null && c21736819vP3 != null && c21736819vP4 != null) {
                int iLJII = c21736819vP.LJII(this.mExifByteOrder);
                int iLJII2 = c21736819vP2.LJII(this.mExifByteOrder);
                int iLJII3 = c21736819vP3.LJII(this.mExifByteOrder);
                int iLJII4 = c21736819vP4.LJII(this.mExifByteOrder);
                if (iLJII < iLJII3 && iLJII2 < iLJII4) {
                    HashMap<String, C21736819vP>[] mapArr = this.mAttributes;
                    HashMap<String, C21736819vP> map = mapArr[i];
                    mapArr[i] = mapArr[i2];
                    mapArr[i2] = map;
                }
            }
        }
    }

    public static double convertRationalLatLonToDouble(String str, String str2) {
        try {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = d + (d2 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private void saveJpegAttributes(InputStream inputStream, OutputStream outputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        C21741619wB c21741619wB = new C21741619wB(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() == -1) {
            c21741619wB.LIZ(-1);
            if (dataInputStream.readByte() == -40) {
                c21741619wB.LIZ(-40);
                c21741619wB.LIZ(-1);
                c21741619wB.LIZ(-31);
                writeExifSegment(c21741619wB, 6);
                byte[] bArr = new byte[4096];
                while (dataInputStream.readByte() == -1) {
                    byte b = dataInputStream.readByte();
                    if (b != -39 && b != -38) {
                        if (b != -31) {
                            c21741619wB.LIZ(-1);
                            c21741619wB.LIZ(b);
                            int unsignedShort = dataInputStream.readUnsignedShort();
                            c21741619wB.LIZJ((short) unsignedShort);
                            int i = unsignedShort - 2;
                            if (i < 0) {
                                throw new IOException("Invalid length");
                            }
                            while (i > 0) {
                                int i2 = dataInputStream.read(bArr, 0, Math.min(i, 4096));
                                if (i2 >= 0) {
                                    c21741619wB.write(bArr, 0, i2);
                                    i -= i2;
                                }
                            }
                        } else {
                            int unsignedShort2 = dataInputStream.readUnsignedShort() - 2;
                            if (unsignedShort2 >= 0) {
                                byte[] bArr2 = new byte[6];
                                if (unsignedShort2 >= 6) {
                                    if (dataInputStream.read(bArr2) == 6) {
                                        if (Arrays.equals(bArr2, IDENTIFIER_EXIF_APP1)) {
                                            int i3 = unsignedShort2 - 6;
                                            if (dataInputStream.skipBytes(i3) != i3) {
                                                throw new IOException("Invalid length");
                                            }
                                        }
                                    } else {
                                        throw new IOException("Invalid exif");
                                    }
                                }
                                c21741619wB.LIZ(-1);
                                c21741619wB.LIZ(b);
                                c21741619wB.LIZJ((short) (unsignedShort2 + 2));
                                if (unsignedShort2 >= 6) {
                                    unsignedShort2 -= 6;
                                    c21741619wB.write(bArr2);
                                }
                                while (unsignedShort2 > 0) {
                                    int i4 = dataInputStream.read(bArr, 0, Math.min(unsignedShort2, 4096));
                                    if (i4 >= 0) {
                                        c21741619wB.write(bArr, 0, i4);
                                        unsignedShort2 -= i4;
                                    }
                                }
                            } else {
                                throw new IOException("Invalid length");
                            }
                        }
                    } else {
                        c21741619wB.LIZ(-1);
                        c21741619wB.LIZ(b);
                        copy(dataInputStream, c21741619wB);
                        return;
                    }
                }
                throw new IOException("Invalid marker");
            }
            throw new IOException("Invalid marker");
        }
        throw new IOException("Invalid marker");
    }

    private void updateImageSizeValues(C21736619vN c21736619vN, int i) throws Throwable {
        C21736819vP c21736819vPLJ;
        C21736819vP c21736819vPLJ2;
        C21736819vP c21736819vP = this.mAttributes[i].get("DefaultCropSize");
        C21736819vP c21736819vP2 = this.mAttributes[i].get("SensorTopBorder");
        C21736819vP c21736819vP3 = this.mAttributes[i].get("SensorLeftBorder");
        C21736819vP c21736819vP4 = this.mAttributes[i].get("SensorBottomBorder");
        C21736819vP c21736819vP5 = this.mAttributes[i].get("SensorRightBorder");
        if (c21736819vP != null) {
            if (c21736819vP.LIZ == 5) {
                C21736919vQ[] c21736919vQArr = (C21736919vQ[]) c21736819vP.LJIIIZ(this.mExifByteOrder);
                if (c21736919vQArr != null && c21736919vQArr.length == 2) {
                    c21736819vPLJ = C21736819vP.LIZLLL(new C21736919vQ[]{c21736919vQArr[0]}, this.mExifByteOrder);
                    c21736819vPLJ2 = C21736819vP.LIZLLL(new C21736919vQ[]{c21736919vQArr[1]}, this.mExifByteOrder);
                } else {
                    return;
                }
            } else {
                int[] iArr = (int[]) c21736819vP.LJIIIZ(this.mExifByteOrder);
                if (iArr != null && iArr.length == 2) {
                    c21736819vPLJ = C21736819vP.LJ(iArr[0], this.mExifByteOrder);
                    c21736819vPLJ2 = C21736819vP.LJ(iArr[1], this.mExifByteOrder);
                } else {
                    return;
                }
            }
            this.mAttributes[i].put("ImageWidth", c21736819vPLJ);
            this.mAttributes[i].put("ImageLength", c21736819vPLJ2);
            return;
        }
        if (c21736819vP2 != null && c21736819vP3 != null && c21736819vP4 != null && c21736819vP5 != null) {
            int iLJII = c21736819vP2.LJII(this.mExifByteOrder);
            int iLJII2 = c21736819vP4.LJII(this.mExifByteOrder);
            int iLJII3 = c21736819vP5.LJII(this.mExifByteOrder);
            int iLJII4 = c21736819vP3.LJII(this.mExifByteOrder);
            if (iLJII2 <= iLJII || iLJII3 <= iLJII4) {
                return;
            }
            C21736819vP c21736819vPLJ3 = C21736819vP.LJ(iLJII2 - iLJII, this.mExifByteOrder);
            C21736819vP c21736819vPLJ4 = C21736819vP.LJ(iLJII3 - iLJII4, this.mExifByteOrder);
            this.mAttributes[i].put("ImageLength", c21736819vPLJ3);
            this.mAttributes[i].put("ImageWidth", c21736819vPLJ4);
            return;
        }
        retrieveJpegImageSize(c21736619vN, i);
    }

    public void setLatLong(double d, double d2) {
        String str;
        String str2;
        if (d >= -90.0d && d <= 90.0d && !Double.isNaN(d)) {
            if (d2 >= -180.0d && d2 <= 180.0d && !Double.isNaN(d2)) {
                if (d >= 0.0d) {
                    str = "N";
                } else {
                    str = "S";
                }
                setAttribute("GPSLatitudeRef", str);
                setAttribute("GPSLatitude", convertDecimalDegree(Math.abs(d)));
                if (d2 >= 0.0d) {
                    str2 = "E";
                } else {
                    str2 = "W";
                }
                setAttribute("GPSLongitudeRef", str2);
                setAttribute("GPSLongitude", convertDecimalDegree(Math.abs(d2)));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Longitude value ");
            sb.append(d2);
            sb.append(" is not valid.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Latitude value ");
        sb2.append(d);
        sb2.append(" is not valid.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void readImageFileDirectory(X.C21736619vN r28, int r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.readImageFileDirectory(X.19vN, int):void");
    }

    private int writeExifSegment(C21741619wB c21741619wB, int i) throws IOException {
        short s;
        C21741919wE[][] c21741919wEArr = EXIF_TAGS;
        int[] iArr = new int[c21741919wEArr.length];
        int[] iArr2 = new int[c21741919wEArr.length];
        for (C21741919wE c21741919wE : EXIF_POINTER_TAGS) {
            removeAttribute(c21741919wE.LIZIZ);
        }
        removeAttribute(JPEG_INTERCHANGE_FORMAT_TAG.LIZIZ);
        removeAttribute(JPEG_INTERCHANGE_FORMAT_LENGTH_TAG.LIZIZ);
        for (int i2 = 0; i2 < EXIF_TAGS.length; i2++) {
            for (Object obj : this.mAttributes[i2].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.mAttributes[i2].remove(entry.getKey());
                }
            }
        }
        if (!this.mAttributes[1].isEmpty()) {
            this.mAttributes[0].put(EXIF_POINTER_TAGS[1].LIZIZ, C21736819vP.LIZIZ(0L, this.mExifByteOrder));
        }
        if (!this.mAttributes[2].isEmpty()) {
            this.mAttributes[0].put(EXIF_POINTER_TAGS[2].LIZIZ, C21736819vP.LIZIZ(0L, this.mExifByteOrder));
        }
        if (!this.mAttributes[3].isEmpty()) {
            this.mAttributes[1].put(EXIF_POINTER_TAGS[3].LIZIZ, C21736819vP.LIZIZ(0L, this.mExifByteOrder));
        }
        if (this.mHasThumbnail) {
            this.mAttributes[4].put(JPEG_INTERCHANGE_FORMAT_TAG.LIZIZ, C21736819vP.LIZIZ(0L, this.mExifByteOrder));
            this.mAttributes[4].put(JPEG_INTERCHANGE_FORMAT_LENGTH_TAG.LIZIZ, C21736819vP.LIZIZ(this.mThumbnailLength, this.mExifByteOrder));
        }
        for (int i3 = 0; i3 < EXIF_TAGS.length; i3++) {
            Iterator<Map.Entry<String, C21736819vP>> it = this.mAttributes[i3].entrySet().iterator();
            int i4 = 0;
            while (it.hasNext()) {
                C21736819vP value = it.next().getValue();
                value.getClass();
                int i5 = IFD_FORMAT_BYTES_PER_FORMAT[value.LIZ] * value.LIZIZ;
                if (i5 > 4) {
                    i4 += i5;
                }
            }
            iArr2[i3] = iArr2[i3] + i4;
        }
        int size = 8;
        for (int i6 = 0; i6 < EXIF_TAGS.length; i6++) {
            if (!this.mAttributes[i6].isEmpty()) {
                iArr[i6] = size;
                size += (this.mAttributes[i6].size() * 12) + 2 + 4 + iArr2[i6];
            }
        }
        if (this.mHasThumbnail) {
            this.mAttributes[4].put(JPEG_INTERCHANGE_FORMAT_TAG.LIZIZ, C21736819vP.LIZIZ(size, this.mExifByteOrder));
            this.mThumbnailOffset = i + size;
            size += this.mThumbnailLength;
        }
        int i7 = size + 8;
        if (DEBUG) {
            for (int i8 = 0; i8 < EXIF_TAGS.length; i8++) {
            }
        }
        if (!this.mAttributes[1].isEmpty()) {
            this.mAttributes[0].put(EXIF_POINTER_TAGS[1].LIZIZ, C21736819vP.LIZIZ(iArr[1], this.mExifByteOrder));
        }
        if (!this.mAttributes[2].isEmpty()) {
            this.mAttributes[0].put(EXIF_POINTER_TAGS[2].LIZIZ, C21736819vP.LIZIZ(iArr[2], this.mExifByteOrder));
        }
        if (!this.mAttributes[3].isEmpty()) {
            this.mAttributes[1].put(EXIF_POINTER_TAGS[3].LIZIZ, C21736819vP.LIZIZ(iArr[3], this.mExifByteOrder));
        }
        c21741619wB.LIZJ((short) i7);
        c21741619wB.write(IDENTIFIER_EXIF_APP1);
        if (this.mExifByteOrder == ByteOrder.BIG_ENDIAN) {
            s = 19789;
        } else {
            s = 18761;
        }
        c21741619wB.LIZJ(s);
        c21741619wB.b = this.mExifByteOrder;
        c21741619wB.LIZJ((short) 42);
        c21741619wB.LIZIZ((int) 8);
        for (int i9 = 0; i9 < EXIF_TAGS.length; i9++) {
            if (!this.mAttributes[i9].isEmpty()) {
                c21741619wB.LIZJ((short) this.mAttributes[i9].size());
                int size2 = iArr[i9] + 2 + (this.mAttributes[i9].size() * 12) + 4;
                for (Map.Entry<String, C21736819vP> entry2 : this.mAttributes[i9].entrySet()) {
                    int i10 = sExifTagMapsForWriting[i9].get(entry2.getKey()).LIZ;
                    C21736819vP value2 = entry2.getValue();
                    value2.getClass();
                    int i11 = IFD_FORMAT_BYTES_PER_FORMAT[value2.LIZ] * value2.LIZIZ;
                    c21741619wB.LIZJ((short) i10);
                    c21741619wB.LIZJ((short) value2.LIZ);
                    c21741619wB.LIZIZ(value2.LIZIZ);
                    if (i11 > 4) {
                        c21741619wB.LIZIZ(size2);
                        size2 += i11;
                    } else {
                        c21741619wB.write(value2.LIZLLL);
                        if (i11 < 4) {
                            do {
                                c21741619wB.LIZ(0);
                                i11++;
                            } while (i11 < 4);
                        }
                    }
                }
                if (i9 == 0 && !this.mAttributes[4].isEmpty()) {
                    c21741619wB.LIZIZ(iArr[4]);
                } else {
                    c21741619wB.LIZIZ((int) 0);
                }
                Iterator<Map.Entry<String, C21736819vP>> it2 = this.mAttributes[i9].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().LIZLLL;
                    if (bArr.length > 4) {
                        c21741619wB.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.mHasThumbnail) {
            c21741619wB.write(getThumbnailBytes());
        }
        c21741619wB.b = ByteOrder.BIG_ENDIAN;
        return i7;
    }

    public void setAttribute(String str, String str2) {
        C21741919wE c21741919wE;
        int i;
        C21736819vP c21736819vP;
        String strRelease;
        String string = str2;
        String str3 = str;
        if (str3 != null) {
            if (TAG_ISO_SPEED_RATINGS.equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            int i2 = 2;
            int i3 = 1;
            if (string != null && sTagSetForCompatibility.contains(str3)) {
                if (str3.equals("GPSTimeStamp")) {
                    Matcher matcher = sGpsTimestampPattern.matcher(string);
                    if (!matcher.find()) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Integer.parseInt(matcher.group(1)));
                    sb.append("/1,");
                    sb.append(Integer.parseInt(matcher.group(2)));
                    sb.append("/1,");
                    sb.append(Integer.parseInt(matcher.group(3)));
                    sb.append("/1");
                    string = StringBuilderCache.release(sb);
                } else {
                    try {
                        string = new C21736919vQ(Double.parseDouble(string)).toString();
                    } catch (NumberFormatException unused) {
                        return;
                    }
                }
            }
            int i4 = 0;
            int i5 = 0;
            while (i5 < EXIF_TAGS.length) {
                if ((i5 != 4 || this.mHasThumbnail) && (c21741919wE = sExifTagMapsForWriting[i5].get(str3)) != null) {
                    if (string == null) {
                        this.mAttributes[i5].remove(str3);
                    } else {
                        Pair<Integer, Integer> pairGuessDataFormat = guessDataFormat(string);
                        if (c21741919wE.LIZJ != ((Integer) pairGuessDataFormat.first).intValue() && c21741919wE.LIZJ != ((Integer) pairGuessDataFormat.second).intValue()) {
                            int i6 = c21741919wE.LIZLLL;
                            if (i6 != -1 && (i6 == ((Integer) pairGuessDataFormat.first).intValue() || c21741919wE.LIZLLL == ((Integer) pairGuessDataFormat.second).intValue())) {
                                i = c21741919wE.LIZLLL;
                            } else {
                                i = c21741919wE.LIZJ;
                                if (i != i3 && i != 7 && i != i2) {
                                    if (DEBUG) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Given tag (");
                                        sb2.append(str3);
                                        sb2.append(") value didn't match with one of expected formats: ");
                                        String[] strArr = IFD_FORMAT_NAMES;
                                        sb2.append(strArr[c21741919wE.LIZJ]);
                                        String strRelease2 = "";
                                        if (c21741919wE.LIZLLL == -1) {
                                            strRelease = "";
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(", ");
                                            sb3.append(strArr[c21741919wE.LIZLLL]);
                                            strRelease = StringBuilderCache.release(sb3);
                                        }
                                        sb2.append(strRelease);
                                        sb2.append(" (guess: ");
                                        sb2.append(strArr[((Integer) pairGuessDataFormat.first).intValue()]);
                                        if (((Integer) pairGuessDataFormat.second).intValue() != -1) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append(", ");
                                            sb4.append(strArr[((Integer) pairGuessDataFormat.second).intValue()]);
                                            strRelease2 = StringBuilderCache.release(sb4);
                                        }
                                        sb2.append(strRelease2);
                                        sb2.append(")");
                                        StringBuilderCache.release(sb2);
                                    }
                                }
                            }
                        } else {
                            i = c21741919wE.LIZJ;
                        }
                        switch (i) {
                            case 1:
                                HashMap<String, C21736819vP> map = this.mAttributes[i5];
                                if (string.length() == 1 && string.charAt(0) >= '0' && string.charAt(0) <= '1') {
                                    c21736819vP = new C21736819vP(1, 1, new byte[]{(byte) (string.charAt(0) - '0')});
                                } else {
                                    byte[] bytes = string.getBytes(ASCII);
                                    c21736819vP = new C21736819vP(1, bytes.length, bytes);
                                }
                                map.put(str3, c21736819vP);
                                break;
                            case 2:
                            case 7:
                                this.mAttributes[i5].put(str3, C21736819vP.LIZ(string));
                                break;
                            case 3:
                                String[] strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                                    iArr[i7] = Integer.parseInt(strArrSplit[i7]);
                                }
                                this.mAttributes[i5].put(str3, C21736819vP.LJFF(iArr, this.mExifByteOrder));
                                break;
                            case 4:
                                String[] strArrSplit2 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i8 = 0; i8 < strArrSplit2.length; i8++) {
                                    jArr[i8] = Long.parseLong(strArrSplit2[i8]);
                                }
                                this.mAttributes[i5].put(str3, C21736819vP.LIZJ(jArr, this.mExifByteOrder));
                                break;
                            case 5:
                                String[] strArrSplit3 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                                C21736919vQ[] c21736919vQArr = new C21736919vQ[strArrSplit3.length];
                                while (i4 < strArrSplit3.length) {
                                    String[] strArrSplit4 = strArrSplit3[i4].split("/", -1);
                                    c21736919vQArr[i4] = new C21736919vQ((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                                    i4++;
                                }
                                this.mAttributes[i5].put(str3, C21736819vP.LIZLLL(c21736919vQArr, this.mExifByteOrder));
                                break;
                            case 9:
                                String[] strArrSplit5 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                                int length = strArrSplit5.length;
                                int[] iArr2 = new int[length];
                                for (int i9 = 0; i9 < strArrSplit5.length; i9++) {
                                    iArr2[i9] = Integer.parseInt(strArrSplit5[i9]);
                                }
                                HashMap<String, C21736819vP> map2 = this.mAttributes[i5];
                                ByteOrder byteOrder = this.mExifByteOrder;
                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[IFD_FORMAT_BYTES_PER_FORMAT[9] * length]);
                                byteBufferWrap.order(byteOrder);
                                for (int i10 = 0; i10 < length; i10++) {
                                    byteBufferWrap.putInt(iArr2[i10]);
                                }
                                map2.put(str3, new C21736819vP(9, length, byteBufferWrap.array()));
                                break;
                            case 10:
                                String[] strArrSplit6 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                                int length2 = strArrSplit6.length;
                                C21736919vQ[] c21736919vQArr2 = new C21736919vQ[length2];
                                int i11 = 0;
                                while (i11 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i11].split("/", -1);
                                    c21736919vQArr2[i11] = new C21736919vQ((long) Double.parseDouble(strArrSplit7[i4]), (long) Double.parseDouble(strArrSplit7[i3]));
                                    i11++;
                                    i3 = 1;
                                    i4 = 0;
                                }
                                HashMap<String, C21736819vP> map3 = this.mAttributes[i5];
                                ByteOrder byteOrder2 = this.mExifByteOrder;
                                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(new byte[IFD_FORMAT_BYTES_PER_FORMAT[10] * length2]);
                                byteBufferWrap2.order(byteOrder2);
                                for (int i12 = 0; i12 < length2; i12++) {
                                    C21736919vQ c21736919vQ = c21736919vQArr2[i12];
                                    byteBufferWrap2.putInt((int) c21736919vQ.LIZ);
                                    byteBufferWrap2.putInt((int) c21736919vQ.LIZIZ);
                                }
                                map3.put(str3, new C21736819vP(10, length2, byteBufferWrap2.array()));
                                break;
                            case 12:
                                String[] strArrSplit8 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                                int length3 = strArrSplit8.length;
                                double[] dArr = new double[length3];
                                for (int i13 = 0; i13 < strArrSplit8.length; i13++) {
                                    dArr[i13] = Double.parseDouble(strArrSplit8[i13]);
                                }
                                HashMap<String, C21736819vP> map4 = this.mAttributes[i5];
                                ByteOrder byteOrder3 = this.mExifByteOrder;
                                ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(new byte[IFD_FORMAT_BYTES_PER_FORMAT[12] * length3]);
                                byteBufferWrap3.order(byteOrder3);
                                for (int i14 = 0; i14 < length3; i14++) {
                                    byteBufferWrap3.putDouble(dArr[i14]);
                                }
                                map4.put(str3, new C21736819vP(12, length3, byteBufferWrap3.array()));
                                break;
                        }
                    }
                }
                i5++;
                i2 = 2;
                i4 = 0;
                i3 = 1;
            }
            return;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0126, code lost:
    
        r18.b = r17.mExifByteOrder;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012a, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062 A[LOOP:0: B:7:0x0022->B:25:0x0062, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0108 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void getJpegAttributes(X.C21736619vN r18, int r19, int r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.getJpegAttributes(X.19vN, int, int):void");
    }
}
